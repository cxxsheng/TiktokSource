package kotlin.jvm.internal;

import X.AbstractC2204171B8i;
import X.C02GB;
import X.C0CZ8;
import X.C0UUF;
import X.C1112070ew6;
import X.C1225960htn;
import X.C1292890jdk;
import X.C1294110jfi;
import X.C1297370jky;
import X.C13KS;
import X.C1759160vln;
import X.C1900440zRf;
import X.C1AA2;
import X.C1ACW;
import X.C1AI5;
import X.C1AIZ;
import X.C1ATY;
import X.C1AVU;
import X.C1AWB;
import X.C1B2U;
import X.C1B40;
import X.C1B4A;
import X.C1B4J;
import X.C1B4M;
import X.C1B4N;
import X.C1B4P;
import X.C1B4Y;
import X.C1B5V;
import X.C1B60;
import X.C1B6H;
import X.C1B6R;
import X.C1B6U;
import X.C1B7G;
import X.C1B7L;
import X.C1B7N;
import X.C1B7Y;
import X.C1B8L;
import X.C1B91;
import X.C1B9U;
import X.C1BAN;
import X.C1BAO;
import X.C1BAP;
import X.C1BAS;
import X.C1BAW;
import X.C1BAX;
import X.C1BD8;
import X.C1BD9;
import X.C1BHO;
import X.C1BHS;
import X.C1BHU;
import X.C1BHZ;
import X.C1BI2;
import X.C1BIE;
import X.C1BJ6;
import X.C1BK5;
import X.C1BLT;
import X.C1BMC;
import X.C1BS7;
import X.C1BS8;
import X.C1BT1;
import X.C1BUC;
import X.C1BUN;
import X.C1BXN;
import X.C2046007t9;
import X.C2132208Gv;
import X.C21331418Td;
import X.C215293197g;
import X.C21635019ez;
import X.C2179111A9y;
import X.C2181321AIl;
import X.C2181581AJl;
import X.C2182511ANa;
import X.C2185081AWx;
import X.C2187021Abp;
import X.C2191521Aj5;
import X.C2191661AjJ;
import X.C2192491Ake;
import X.C2192501Akf;
import X.C2192931AlM;
import X.C2193791Amk;
import X.C2194911AoY;
import X.C2195101Aor;
import X.C2195171Aoy;
import X.C2195431ApO;
import X.C2195511ApW;
import X.C2195591Ape;
import X.C2195611Apg;
import X.C2195691Apo;
import X.C2195981AqH;
import X.C2196061AqP;
import X.C2196811Arc;
import X.C2198091Atg;
import X.C2199881AwZ;
import X.C2200121Awx;
import X.C2200341AxJ;
import X.C2200521Axb;
import X.C2201461Az7;
import X.C2201911Azq;
import X.C2201991Azy;
import X.C2202021B0b;
import X.C2202831B3e;
import X.C2202901B3l;
import X.C2203261B4v;
import X.C2203321B5b;
import X.C2203811B6y;
import X.C2204241B8p;
import X.C2204301B8v;
import X.C2204311B8w;
import X.C2205031BBq;
import X.C2205691BEe;
import X.C2205981BFh;
import X.C2206301BGn;
import X.C2206391BGw;
import X.C2206961BJb;
import X.C2207051BJk;
import X.C2207401BKt;
import X.C2207521BLf;
import X.C2207571BLk;
import X.C2207711BLy;
import X.C2208081BNj;
import X.C2208091BNk;
import X.C2376101Ht7;
import X.C568730MCe;
import X.C579910Mi2;
import X.C814970VrI;
import X.C855740Xar;
import X.C969530bEC;
import X.InterfaceC2182901AOn;
import X.InterfaceC2201411Az2;
import X.InterfaceC2201431Az4;
import X.InterfaceC2204751BAo;
import X.InterpolatorC699100RNp;
import X.InterpolatorC699110RNq;
import Y.AComparatorS63S0000000_9;
import Y.AComparatorS820S0100000_44;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextPaint;
import android.util.ArrayMap;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.viewpager2.widget.CompositePageTransformer;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.banner.DuxFadingPageTransformer;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutLongPressPanelAB;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutLongPressPanelConfig;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutTabPreloadExperiment;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.lynx.HangoutLynxLoadPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.presenter.UserInfoClickPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.publish.HangoutPublishCardBindPresenter;
import com.bytedance.ies.ugc.aweme.hangout.settings.SearchPhotosDetailConfig;
import com.bytedance.ies.ugc.aweme.hangout.settings.SearchPhotosDetailDefault;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.ies.ugc.aweme.learning.presenter.LearningRefreshPresenter;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningLaunchStatistics;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.novel.setting.NovelNotificationConfig;
import com.bytedance.novel.setting.NovelNotificationSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.HomePageScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.service.IMFPageService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.adaptation.exp.BottomTabHeightOptimizeExp;
import com.ss.android.ugc.aweme.api.IHomepageComplexService;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.c2feed.exp.AutoRefreshConfig;
import com.ss.android.ugc.aweme.c2feed.exp.C2AutoRefreshConfigExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2CoverPreloadAdaptionExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2DoubleToSingleDelayExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2EnablePullToRefresh;
import com.ss.android.ugc.aweme.c2feed.exp.C2FeedLoadingAnimationOptExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2FeedSearchExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFloatPlayerExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecommendExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2SwitchDirectlyMonitorSettings;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2feed.exp.PreviewAutoRefreshExp;
import com.ss.android.ugc.aweme.c2feed.exp.PreviewRefreshConfig;
import com.ss.android.ugc.aweme.c2feed.flow.handler.C2CoverPreloadHandlerV2;
import com.ss.android.ugc.aweme.c2feed.helper.ExitMethod;
import com.ss.android.ugc.aweme.c2feed.helper.SurfaceSlidesAnimModelProvider;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.api.IC2HubbleAlienCardService;
import com.ss.android.ugc.aweme.c2page.api.IC2PageDeprecatedService;
import com.ss.android.ugc.aweme.c2page.common.exp.C2TitleOpt;
import com.ss.android.ugc.aweme.c2page.common.exp.C2TitleOptConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.InitStyle;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.dislike.ActionPanel;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2FirstFrameSupportExp;
import com.ss.android.ugc.aweme.c2page.impl.experiment.DppDeleteDataRefOpt;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.ad.live.AdLiveCardPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.ad.photo.AdPhotoCardPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.ad.video.AdVideoCardPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2ActionPanel;
import com.ss.android.ugc.aweme.c2page.impl.service.C2CardServiceImpl;
import com.ss.android.ugc.aweme.c2page.impl.service.C2FeedMobServiceImpl;
import com.ss.android.ugc.aweme.c2page.impl.service.C2HubbleAlienCardServiceImpl;
import com.ss.android.ugc.aweme.c2page.impl.service.C2PageDeprecatedServiceImpl;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2DisableButtonFoldExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntranceBoostExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryEasyQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryReturnStrongExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryRoundQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressConditionGuideExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomepageTabClickSettingsBtnExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceConfigExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceCrashFixExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchToSingleFallbackExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchTouchInterceptorFallbackExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchViewInflateOpt;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewBoostExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PrfMonitorInjectExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecActionPanelBackOpt;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecBackBtnLongClickExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecDiskCacheCountExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecFastRefreshOpt;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecFeedMotionEventFilterOpt;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecPreApiDiskImgExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecPreloadApiSaveDiskExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryWeakAB;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchDirectlySnackBarExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchPreviewClickOptimizeExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2VideoSurfaceOpt;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeExp;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeStrategy;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.EffectiveConditionAction;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.card.presenter.CardShownOptPresenter;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.card.presenter.GuidePresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.IDspLargeFontHelper;
import com.ss.android.ugc.aweme.dsp.collect.shareguide.ShareCollectDialogManager;
import com.ss.android.ugc.aweme.dsp.common.api.ConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.dsp.common.api.RelatedApi;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.dsp.settings.MusicRouteTraceConfig;
import com.ss.android.ugc.aweme.exp.C2PrefetchStrategy;
import com.ss.android.ugc.aweme.exp.C2RecSyncFrameStateOptExp;
import com.ss.android.ugc.aweme.experiment.C2HomeBackgroundStrategyConfig;
import com.ss.android.ugc.aweme.experiment.C2HomeBackgroundStrategyExp;
import com.ss.android.ugc.aweme.experiment.C2RecFeedBackStrategy;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.HpBottomTabIconTextStyleExp;
import com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment;
import com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.experiment.MiniLunaCommerceV2;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.external.RequestType;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DPPDetailAnimReplaceExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed.DppCardValidShowMobPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedNewShowMobExp;
import com.ss.android.ugc.aweme.feed.experiment.C2InteractiveEntryTouchOpt;
import com.ss.android.ugc.aweme.feed.experiment.CommonInteractiveTouchMobExp;
import com.ss.android.ugc.aweme.feed.experiment.TouchOptConfig;
import com.ss.android.ugc.aweme.feed.logger.internal.HunterLoggerManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutPublishInfo;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.fund.base.utils.FeelGoodApi;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.api.VideoRedPacketApi;
import com.ss.android.ugc.aweme.fund.transfer.api.TransferApi;
import com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor;
import com.ss.android.ugc.aweme.homepage.experiment.C2BackPressAnimOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeLeftSlideExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageShadowConfigExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageUIConfigExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpTopTabChangeShadowColorExp;
import com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.IDefaultHomeDataFactory;
import com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.impl.defaultimpl.DefaultHomeDataFactoryDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.DefaultHomeTabDataVerifyFactoryImpl;
import com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.IHomeTabDataVerifyFactory;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobUnifyExp;
import com.ss.android.ugc.aweme.homepage.tab.top.ISpecialContentViewModify;
import com.ss.android.ugc.aweme.homepage.tab.ui.lottie.HomeLottieView;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTakeoverBadgeHideInFrameworkAB;
import com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelCleanAB;
import com.ss.android.ugc.aweme.hotspot.ab.skylight.HotSpotSkylightPrefetchEventAB;
import com.ss.android.ugc.aweme.hubble.api.service.IHubbleService;
import com.ss.android.ugc.aweme.hubble.feed.mob.MobExtKt;
import com.ss.android.ugc.aweme.hubble.feed.presenter.CardValidShowPresenter;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNetMonitorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicLunaInstance;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetMonitorInterceptor;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXKevaUtils;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAvatarSettings;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAvatarSettingsModel;
import com.ss.android.ugc.aweme.kiwi.redux.QReducerDelegate;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legou.biz.api.FontModeSyncServiceDefaultImpl;
import com.ss.android.ugc.aweme.luckytimer.MusicLuckyTimerServiceWrapperImpl;
import com.ss.android.ugc.aweme.main.experiment.ExitBackToastTimeAdjustConfig;
import com.ss.android.ugc.aweme.main.experiment.HpFixTopTabPageSelectedFromTetris;
import com.ss.android.ugc.aweme.main.landing.boot.BootLandingServiceImpl;
import com.ss.android.ugc.aweme.miniluna.api.LunaHeaderInterceptor;
import com.ss.android.ugc.aweme.miniluna.collection.shareguide.LunaShareCollectDialogManager;
import com.ss.android.ugc.aweme.miniluna.idl.user.GetMySubscriptionsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import com.ss.android.ugc.aweme.miniluna.util.VipQuitUtil;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresherV1;
import com.ss.android.ugc.aweme.miniluna.util.lunaactivitytracker.MiniLunaSceneTracker;
import com.ss.android.ugc.aweme.miniluna.vip.MiniLunaCommerceConfig;
import com.ss.android.ugc.aweme.miniluna.vip.TrackVipListener;
import com.ss.android.ugc.aweme.miniluna.vip.UpsellInfoReresher;
import com.ss.android.ugc.aweme.miniluna.vip.network.ILunaPayApi;
import com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo;
import com.ss.android.ugc.aweme.miniluna.viprefactor.api.CommerceInfoApi;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardAutoPlay;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedFastLoadMoreOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedPerfOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlacerRevisitVideoExp;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPreloadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLVideoDynamicInsertConfig;
import com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.CancelReason;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.InnerActionInsertDataCreator;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.InsertType;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.NewUserDidInsertDataCreator;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.PublishInsertDataCreator;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.config.MLChannelLongPressPanelAB;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.config.MLChannelLongPressPanelConfig;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLBannerCoverPreloadExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoConfigExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerBigShowCntMax;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerMultiEnable;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshOptSetting;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.CacheType;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerDataError;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerInsertSource;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.LoadMoreSource;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.RefreshSource;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.layout.LayoutStrategySource;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.layout.MLChannelLayoutConfig;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.OutFlowParamsManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.RepeatFilter;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.ComplexCardStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme.AwemeUpdateManager;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils;
import com.ss.android.ugc.aweme.music.MusicServiceController;
import com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerControllerProvider;
import com.ss.android.ugc.aweme.musiclist.player.MusicServicePlayerControllerProvider;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadSmallBreakPointOptExperiment;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.experiment.FoldProfilePageOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenCommonExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadDYMLOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadJXOutFlowDrop3Experiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadJXOutFlowDrop3ExperimentV2;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadJXOutFlowRequestCountExperiment;
import com.ss.android.ugc.aweme.payment.adcharge.AdChargeLogIdInterceptor;
import com.ss.android.ugc.aweme.payment.api.PaymentADChargeAPI;
import com.ss.android.ugc.aweme.payment.inject.IPaymentInjectNetworkService;
import com.ss.android.ugc.aweme.payment.service.PaymentInjectNetworkService;
import com.ss.android.ugc.aweme.player.plugin.event.AudioEventContext;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.playkit.common.Logger;
import com.ss.android.ugc.aweme.playlet.api.PlayletTabFeedApi;
import com.ss.android.ugc.aweme.playlet.api.PlayletTabSkyWindowApi;
import com.ss.android.ugc.aweme.playlet.exp.PlayletTabSingleFirstFrameOptExperiment;
import com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushSetting;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartFetchExp;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartPreloadConfig;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.service.MFPageServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.publish.IPublishRetryService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewScene;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import com.ss.android.ugc.aweme.settings.Target34AdaptionSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.mesentra.MsgHeaderUEAb;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.ui.DspLargeFontHelper;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.jingxuan.preview.cover.ProfileCoverPreviewScene;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.editor.components.album.data.model.MediaType;
import com.ss.ugc.android.editor.components.album.data.model.MimeType;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.GofeedBizStruct;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushClient;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class AFLambdaS344S0000000_46 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(580);
    public final int $t;

    public static AFLambdaS344S0000000_46 get$arr$(int i) {
        AFLambdaS344S0000000_46 aFLambdaS344S0000000_46 = (AFLambdaS344S0000000_46) arr$.get(i);
        if (aFLambdaS344S0000000_46 != null) {
            return aFLambdaS344S0000000_46;
        }
        arr$.compareAndSet(i, null, new AFLambdaS344S0000000_46(i));
        return (AFLambdaS344S0000000_46) arr$.get(i);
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
                return ProfileManager.VERSION;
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
                return MiPushClient.COMMAND_REGISTER;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static final Object invoke$15(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.FALSE;
    }

    public static final Object invoke$16(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "home_side_bar";
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return MainTitleTagStyle.VIP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "HOME";
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$372(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "my_playlist";
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return MainTitleTagStyle.VIP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "into retry logic this";
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "into error logic";
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "parse tradeInfo error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "parse payInfo error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "context not provided in host";
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "start process purchaseOffer method";
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return "试听中｜去汽水免费听完整版";
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new int[2];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS344S0000000_46(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new UserInfoClickPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return LargeFontModeService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C2CardServiceImpl.LJIILIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2Card() { // from class: X.1B8r
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new HangoutLynxLoadPresenter());
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final boolean LJJIZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return HangoutUtilsKt.LIZJ(aweme);
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d150f);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(ActionPanel.M);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Point();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2Card() { // from class: X.1B8q
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new HangoutPublishCardBindPresenter());
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final boolean LJJIZ(Aweme aweme) {
                HangoutPublishInfo hangoutPublishInfoLJFF;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (!AwemeUtilKt.isFromNotes(aweme)) {
                    return false;
                }
                Lazy lazy = HangoutUtilsKt.LIZ;
                HangoutClientExtra hangoutClientExtra = aweme.getHangoutClientExtra();
                if (hangoutClientExtra == null || (hangoutPublishInfoLJFF = hangoutClientExtra.LJFF()) == null || hangoutPublishInfoLJFF.LIZIZ()) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d150e);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C215293197g.LIZIZ.LJJIII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C215293197g.LIZIZ.LJJIII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C215293197g.LIZIZ.LJJIII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAX() { // from class: X.1BAU
            @Override // X.C1BAX, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILIIL());
                C1BAV.LIZJ(mutableList, Reflection.getOrCreateKotlinClass(C1BB8.class), new AdLiveCardPresenter());
                return mutableList;
            }

            @Override // X.C1BAX, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<C2Section> LJIILL() {
                List<C2Section> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILL());
                mutableList.add(new C1685540tr3());
                mutableList.add(new C1685530tr2());
                return mutableList;
            }

            @Override // X.C1BAX, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final boolean LJJIZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Map<Object, KClass<? extends C2Section>> map = C2204521B9r.LIZ;
                if (aweme.getAwemeType() == 101 && C1975207hj.LIZ(aweme)) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAW() { // from class: X.1BAT
            @Override // X.C1BAW, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final String LJJIJIIJIL() {
                return "long_article";
            }

            @Override // X.C1BAW, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILIIL());
                C1BAV.LIZJ(mutableList, Reflection.getOrCreateKotlinClass(C1BE1.class), new AbstractC2204171B8i() { // from class: X.1BFD
                    @Override // X.AbstractC2204171B8i
                    public final void onCardClick() {
                        FragmentActivity fragmentActivity;
                        int iIntValue;
                        String aid;
                        String aid2;
                        if (C2204521B9r.LJI(getCardContext()) || C2204521B9r.LJFF(getCardContext())) {
                            return;
                        }
                        Context context = getPageContext().getContext();
                        SurfaceView surfaceView = null;
                        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                            View view = getCardContext().k;
                            C1070690drM c1070690drMLIZ = C1070840drb.LIZ(fragmentActivity);
                            C1070670drK c1070670drK = new C1070670drK();
                            c1070670drK.LIZ = C569080MDn.LIZ(getPageContext());
                            c1070670drK.LJFF = true;
                            Integer num = 1;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            c1070670drK.LJI = iIntValue;
                            Aweme aweme = getAweme();
                            if (aweme == null || (aid = aweme.getAid()) == null) {
                                aid = "";
                            }
                            c1070690drMLIZ.LIZ(c1070670drK.LIZ(aid));
                            c1070690drMLIZ.LIZIZ(getAweme());
                            if (view != null) {
                                LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                                Aweme aweme2 = getAweme();
                                if (aweme2 != null) {
                                    aid2 = aweme2.getAid();
                                } else {
                                    aid2 = null;
                                }
                                SlidesStaggerScaleAnimStore.LIZLLL(aid2, view, false, true, new SurfaceSlidesAnimModelProvider(fragmentActivity, view, surfaceView, 28));
                                c1070690drMLIZ.LIZ.withBundleAnimation(ActivityOptionsCompat.LIZJ(view, 0, 0, view.getWidth(), view.getHeight()).toBundle());
                            }
                            c1070690drMLIZ.LIZ.open();
                        }
                    }
                });
                return mutableList;
            }

            @Override // X.C1BAW, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<C2Section> LJIILL() {
                List<C2Section> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILL());
                C1BAV.LIZIZ(mutableList, Reflection.getOrCreateKotlinClass(C1BAM.class), new C1BAM(new AbstractC2204631BAc() { // from class: X.1BAa
                    @Override // X.AbstractC2204631BAc
                    public final int LIZ() {
                        return R.layout.__res_0x7f0d111d;
                    }

                    @Override // X.AbstractC2204171B8i
                    public final void onBindData(Aweme aweme) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        super.onBindData(aweme);
                        View viewFindViewById = findViewById(R.id.cyr);
                        if (getCardContext().LJ().LIZJ.LJFF) {
                            if (viewFindViewById != null) {
                                ViewExtensionsKt.LJIIIIZZ(viewFindViewById);
                            }
                        } else {
                            if (viewFindViewById == null) {
                                return;
                            }
                            ViewExtensionsKt.makeGone(viewFindViewById);
                        }
                    }
                }));
                C2204521B9r.LIZIZ(mutableList, this);
                return mutableList;
            }

            @Override // X.C1BAW, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final boolean LJJIZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return C21629519e6.LJJIJL(aweme);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2204241B8p();
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAP();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAN();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAP() { // from class: X.1BAQ
            @Override // X.C1BAP, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILIIL());
                C1BAV.LIZ(Reflection.getOrCreateKotlinClass(C1687880tup.class), mutableList);
                C1BAV.LIZJ(mutableList, Reflection.getOrCreateKotlinClass(C2205311BCs.class), new AdVideoCardPresenter());
                return mutableList;
            }

            @Override // X.C1BAP, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<C2Section> LJIILL() {
                List<C2Section> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILL());
                mutableList.add(new C1685540tr3());
                mutableList.add(new C1685530tr2());
                return mutableList;
            }

            @Override // X.C1BAP, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final boolean LJJIZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Map<Object, KClass<? extends C2Section>> map = C2204521B9r.LIZ;
                if (aweme.getAwemeType() != 101 && aweme.getAwemeType() != 68 && !C1BCM.LJI(aweme) && !C1BKR.LIZIZ.LJIIZILJ(aweme) && C1975207hj.LIZ(aweme)) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BAW() { // from class: X.1BAR
            @Override // X.C1BAW, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILIIL());
                C1BAV.LIZJ(mutableList, Reflection.getOrCreateKotlinClass(C1BE1.class), new AdPhotoCardPresenter());
                C1BAV.LIZ(Reflection.getOrCreateKotlinClass(C1687880tup.class), mutableList);
                return mutableList;
            }

            @Override // X.C1BAW, X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<C2Section> LJIILL() {
                List<C2Section> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILL());
                mutableList.add(new C1685530tr2());
                mutableList.add(new C1685540tr3());
                return mutableList;
            }

            @Override // X.C1BAW, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final boolean LJJIZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Map<Object, KClass<? extends C2Section>> map = C2204521B9r.LIZ;
                if (aweme.getAwemeType() == 68 && C1975207hj.LIZ(aweme)) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(C2ActionPanel.I);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Point();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2205981BFh();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C2FeedMobServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C215293197g.LIZIZ.LJJIII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C215293197g.LIZIZ.LJJIII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C215293197g.LIZIZ.LJJIII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Keva.getRepo("C2LandingStore");
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Keva.getRepo("c2_landing_optimize_store");
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new AbstractC2204171B8i() { // from class: X.1BBF
            @Override // X.AbstractC2204171B8i
            public final void onCardClick() {
                getPageContext().M70(C1BBG.LIZ, IDispatcher.EventType.NONE);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new GuidePresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new AbstractC2204171B8i() { // from class: X.1BBu
            @Override // X.AbstractC2204171B8i
            public final void onCardClick() {
                if (C2LandingOptimizeExp.LIZ()) {
                    CoroutineScope coroutineScope = C2LandingOptimizeStrategy.LIZ;
                    C2LandingOptimizeStrategy.LIZ(EffectiveConditionAction.CLICK_CARD);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new CardShownOptPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new RelatedInfoManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Point();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C2FeedMobServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C2FeedMobServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new ShareCollectDialogManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2192501Akf(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2191521Aj5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195611Apg(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195591Ape();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195981AqH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195431ApO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195511ApW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195171Aoy(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1AIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195511ApW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195511ApW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return LearningLaunchStatistics.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Object() { // from class: X.1Avb
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new DppCardValidShowMobPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1B9U(null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new AbstractC2204171B8i() { // from class: X.1B0W
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                View rootView = getRootView();
                if (rootView != null) {
                    rootView.setVisibility(8);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return LearningLaunchStatistics.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new LruCache(10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C1BXN.LIZIZ.U7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new WeakHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new WeakHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return ActivityTopicTabServiceImpl.LJJIII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return LearningLaunchStatistics.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return BootLandingServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return HomePageDiffAbilityDefaultImpl.LJJIJIIJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new CardValidShowPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BD9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new LearningRefreshPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new AbstractC2204171B8i() { // from class: X.1BBH
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.onBindData(aweme);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new AbstractC2204171B8i() { // from class: X.1BD3
            @Override // X.AbstractC2204171B8i
            public final void onCardClick() {
                String str;
                super.onCardClick();
                HashMap<String, String> mapLIZIZ = MobExtKt.LIZIZ(getCardContext());
                C1BBI ctx = MobExtKt.LIZJ(this, getCardContext().c);
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Aweme aweme = ctx.LIZ;
                if (aweme != null) {
                    if (C1BCM.LJIJ(aweme)) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                    MobExtKt.LIZ(eventMapBuilderNewBuilder, ctx);
                    eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(ctx.LIZ)));
                    eventMapBuilderNewBuilder.appendParam("rank", String.valueOf(ctx.LJ));
                    eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
                    eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
                    eventMapBuilderNewBuilder.appendParam("btm", C1231880i3L.LJFF(ctx.LIZJ));
                    eventMapBuilderNewBuilder.appendParam("recommended_rank", C1230240i0h.LIZ(ctx.LIZ));
                    C1231880i3L.LJ(eventMapBuilderNewBuilder, aweme);
                    C1231880i3L.LIZJ(eventMapBuilderNewBuilder, aweme);
                    C1231880i3L.LIZIZ(eventMapBuilderNewBuilder, aweme);
                    eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) mapLIZIZ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("middle_page_content_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "c2MobMiddlePageClick", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/image/CoverCutInfo;Ljava/util/Map;)V", ProfileManager.VERSION);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1BD8();
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return DspHelper.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195691Apo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Keva.getRepo("learning_feed_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NitaViewFactory() { // from class: com.ss.android.ugc.aweme.innerpush.preload.InnerPushViewPreloader$nitaViewFactory$2$1
            @Override // com.bytedance.nita.view.NitaViewFactory
            public String name() {
                return NitaViewFactory.DefaultImpls.name(this);
            }

            @Override // com.bytedance.nita.view.NitaViewFactory
            public View inflate(Context context, ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewInflate = LayoutInflater.from(AppContextManager.INSTANCE.getApplicationContext()).inflate(i, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate);
                return viewInflate;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new MusicLuckyTimerServiceWrapperImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return LearningLaunchStatistics.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new LunaShareCollectDialogManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return LearningLaunchStatistics.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new VipQuitUtil();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new MiniLunaSceneTracker();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new TrackVipListener();
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new UpsellResponse();
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new UpsellInfoReresher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new CommerceInfoRepo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2201911Azq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C1900440zRf.LJFF(R.string.__res_0x7f116797);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C1900440zRf.LJFF(R.string.__res_0x7f115641);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2200121Awx();
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new TeenModeStatusListener() { // from class: X.1B5w
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
                if (z) {
                    MLVideoChannelCacheManager mLVideoChannelCacheManager = MLVideoChannelCacheManager.LIZ;
                    PullType pullType = PullType.TEEN_MODE_CHANGE;
                    mLVideoChannelCacheManager.getClass();
                    MLVideoChannelCacheManager.LJFF = pullType;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2200521Axb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel.K);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterfaceC2201411Az2() { // from class: X.1Az3
            @Override // X.InterfaceC2201411Az2
            public final void LIZ() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new PlaybackStateCompat.Builder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1B60();
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new TeenModeStatusListener() { // from class: X.1B62
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
                if (z) {
                    MLVideoChannelCacheManager mLVideoChannelCacheManager = MLVideoChannelCacheManager.LIZ;
                    PullType pullType = PullType.TEEN_MODE_CHANGE;
                    mLVideoChannelCacheManager.getClass();
                    MLVideoChannelCacheManager.LJFF = pullType;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return MLChannelLayoutConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return MLChannelLayoutConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return MLChannelLayoutConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return MLChannelLayoutConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Keva.getRepo("keva_banner_card_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return DspHelper.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2198091Atg();
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2181321AIl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return DspHelper.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2198091Atg();
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2181321AIl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2192491Ake();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new PlaybackStateCompat.Builder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Choreographer.getInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195101Aor(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new AudioEventContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterfaceC2201431Az4() { // from class: X.1Az5
            @Override // X.InterfaceC2201431Az4
            public final void LIZ() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new PlaybackStateCompat.Builder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2195511ApW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("playlet_center_page_enter_info_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload$skylightManualNetworkTagProvider$2$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload$skylightPreloadNetworkTagProvider$2$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.playlet.cinema.repository.PlayletCinemaCardFeedRepository$tabManualNetworkTagProvider$2$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.playlet.cinema.repository.PlayletCinemaCardFeedRepository$tabPreloadNetworkTagProvider$2$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Keva.getRepo("playlet_custom_push");
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload$skylightManualNetworkTagProvider$2$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload$skylightPreloadNetworkTagProvider$2$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload$tabManualNetworkTagProvider$2$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload$tabPreloadNetworkTagProvider$2$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1AVU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterfaceC2182901AOn() { // from class: X.1AOm
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2182511ANa();
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2187021Abp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Keva.getRepo("GoldLikeStorage");
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C2046007t9.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C2046007t9.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C1297370jky.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C2046007t9.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C1297370jky.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C1297370jky.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new ProfileCoverPreviewScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2201911Azq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2200341AxJ(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new m.l.lynx.svs.svsimpl.initialize.xaudio.AudioEventContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C2CoverPreloadHandlerV2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Keva.getRepo("c2_framework_helper");
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("c2_recommend_guide", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C855740Xar.LIZ.getClass();
        C855740Xar.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C855740Xar.LIZ.getClass();
        C855740Xar.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(C2SwitchPreviewClickOptimizeExp.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699100RNp(0.15f, 0.12f, 0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IC2CardService.LIZ.getClass();
        return IC2CardService.Companion.LIZ().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699100RNp(0.15f, 0.12f, 0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699100RNp(0.15f, 0.12f, 0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Float.valueOf(C2RecommendExp.LIZ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IC2CardService.LIZ.getClass();
        return IC2CardService.Companion.LIZ().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IC2CardService.LIZ.getClass();
        return IC2CardService.Companion.LIZ().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return IMusicListPlayerControllerProvider.DefaultImpls.createMusicServiceImpl$default(MusicServicePlayerControllerProvider.LIZLLL(), false, false, 3, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return (IDspPluginGlueService) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699100RNp(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699100RNp(0.0f, 0.0f, 0.4f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699100RNp(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return SettingsManager.getInstance().getStringValue("default_key", "去汽水听");
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if (C2PrefetchStrategy.LIZ() == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if (C2PrefetchStrategy.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if (C2PrefetchStrategy.LIZ() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (C2PrefetchStrategy.LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if (C2PrefetchStrategy.LIZ() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Long.valueOf(LocationStateOptAB.LIZ() / 10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if ((LocationStateOptAB.LIZ() & 4) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if ((LocationStateOptAB.LIZ() & 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if ((LocationStateOptAB.LIZ() & 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return HunterLoggerManager.LIZIZ().LIZ("feed", "common", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return ABManager.getInstance().getStringValue(true, "awepay_video_rp_receive_lynx_page", 31744, "0");
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return HunterLoggerManager.LIZIZ().LIZ("Survey", "21", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return HunterLoggerManager.LIZIZ().LIZ("Survey", "31", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return HunterLoggerManager.LIZIZ().LIZ("Survey", "AI", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return C2PreviewSettingImpl.LJ().getSetting();
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(IFoldCommonServiceDelegate.INSTANCE.isFoldDevice());
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(IPadCommonServiceDelegate.INSTANCE.isPad());
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return (IHubbleService) ServiceManager.get().getService(IHubbleService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_msg_list_event_pitaya", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_group_create_schema_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy lazy = CloneXKevaUtils.LIZ;
        return Keva.getRepo("clonex_avatar_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return IMProxy.get().getInteractionService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(C1294110jfi.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(C1294110jfi.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(NearbyServiceImpl.LIZIZ().LLLIIII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Collections.synchronizedMap(new ArrayMap());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new DuxFadingPageTransformer());
        return compositePageTransformer;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C1B5V.LIZ = true;
        C21331418Td.LIZIZ("has other insert, abort new user did request");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699100RNp(0.15f, 0.12f, 0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("homepage_mediumvideo_enable_duplication_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(MLScrollPreloadAllCardVideoConfigExperiments.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(MLChannelFeedPerfOpt.LIZ().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(MLChannelFeedPerfOpt.LIZ().LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(PreloadSetting.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(PreloadSetting.LIZ().LJIILL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        String strLJIIL = PreloadSetting.LIZ().LJIIL();
        if (strLJIIL == null) {
            return "";
        }
        return strLJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Float.valueOf(PreloadSetting.LIZ().LJIILIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(MLScrollPreloadAllCardVideoExperiments.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(MLChannelFeedPerfOpt.LIZ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(PreloadSetting.LIZ().LJIILJJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(PreloadSetting.LIZ().LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(PreloadSetting.LIZ().LJIILLIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Long.valueOf(PreloadSetting.LIZ().LJIIZILJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Long.valueOf(MLScrollPreloadAllCardVideoConfigExperiments.LIZ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(PreloadSetting.LIZ().LJIJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy lazy = MLChannelLayoutConfig.LIZ;
        return MLChannelLayoutConfig.LIZIZ(LayoutStrategySource.OTHERS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) HomePageScreenUtils.LIZ, (CharSequence) "oneplus", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IC2CardService.LIZ.getClass();
        return IC2CardService.Companion.LIZ().LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IC2CardService.LIZ.getClass();
        return IC2CardService.Companion.LIZ().LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy lazy = MLChannelLayoutConfig.LIZ;
        return MLChannelLayoutConfig.LIZIZ(LayoutStrategySource.LAYOUT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy lazy = MLChannelLayoutConfig.LIZ;
        return MLChannelLayoutConfig.LIZIZ(LayoutStrategySource.CACHE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) HomePageScreenUtils.LIZ, (CharSequence) "samsung", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) HomePageScreenUtils.LIZ, (CharSequence) "vivo", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1759160vln(R.layout.__res_0x7f0d05fd, "c2feed_inner_footer_xml");
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1759160vln(R.layout.__res_0x7f0d05fe, "c2feed_inner_header_xml");
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1759160vln(R.layout.__res_0x7f0d05fc, "c2feed_inner_root_normal_xml");
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1759160vln(R.layout.__res_0x7f0d05f9, "c2feed_inner_root_base_xml");
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) HomePageScreenUtils.LIZ, (CharSequence) "xiaomi", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("series_tab_watch_for_free_request", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return HunterLoggerManager.LIZIZ().LIZ("profile", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return (IPublishRetryService) ServiceManagerExt.getOrNull(IPublishRetryService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C1AI5(AIGCPhotoPreviewScene.PreviewMode.NORMAL_PREVIEW, CollectionsKt__CollectionsKt.emptyList(), false, -1, -1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return SettingsManager.getInstance().getStringValue("social_bottom_bar_text", "去汽水听 TA 喜欢的音乐");
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new DuxFadingPageTransformer());
        return compositePageTransformer;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return IMusicListPlayerControllerProvider.DefaultImpls.createMusicServiceImpl$default(MusicServicePlayerControllerProvider.LIZLLL(), false, false, 3, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699100RNp(0.25f, 0.1f, 0.25f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(C1AWB.LIZ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(C1AWB.LIZ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new C568730MCe(MediaType.VIDEO, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2EnablePullToRefresh c2EnablePullToRefresh = C2EnablePullToRefresh.LIZ;
        boolean z = true;
        if (C2EnablePullToRefresh.LJJ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IC2CardService.LIZ.getClass();
        return IC2CardService.Companion.LIZ().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(C1294110jfi.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2ViewHelper.LIZ.getClass();
        return Integer.valueOf(C2ViewHelper.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
        return new C1BHO(new C1BHS(defaultExecutor, "C2ClickPrefetchHelper"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2HubbleAlienCardService.class, false);
        if (serviceFromMap != null) {
            return (IC2HubbleAlienCardService) serviceFromMap;
        }
        return C2HubbleAlienCardServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_anim_card_replace_cover", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_rec_photo_router", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2TitleOptConfig c2TitleOptConfig = C2TitleOpt.LIZIZ;
        C2TitleOptConfig c2TitleOptConfig2 = (C2TitleOptConfig) aBManager.getValueSafely(true, "c2_title_opt", 31744, C2TitleOptConfig.class, c2TitleOptConfig);
        if (c2TitleOptConfig2 != null) {
            return c2TitleOptConfig2;
        }
        return c2TitleOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_auto_refresh_anim_fix_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_feed_fail_icon_lazy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_nita_preload_context_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "dpp_c2_flow_date_ref_delete_opt", 31744, 0);
        Lazy lazy = DppDeleteDataRefOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        return (IPublishRetryService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IPublishRetryService.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_enable_click_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_back_with_alpha_anim", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_bottom_tab_prefetch_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_quick_init_enter_method", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2206961BJb c2206961BJb = C2EntranceBoostExp.LIZ;
        C2206961BJb c2206961BJb2 = (C2206961BJb) aBManager.getValueSafely(true, "c2_entrance_boost", 31744, C2206961BJb.class, c2206961BJb);
        if (c2206961BJb2 != null) {
            return c2206961BJb2;
        }
        return c2206961BJb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_entry_continue_drag_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2207711BLy c2207711BLy = C2EntryEasyQuitExp.LIZ;
        C2207711BLy c2207711BLy2 = (C2207711BLy) aBManager.getValueSafely(true, "c2_entry_new_strategy_v2", 31744, C2207711BLy.class, c2207711BLy);
        if (c2207711BLy2 != null) {
            return c2207711BLy2;
        }
        return c2207711BLy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2207521BLf c2207521BLf = C2EntryReturnStrongExp.LIZ;
        C2207521BLf c2207521BLf2 = (C2207521BLf) aBManager.getValueSafely(true, "c2_entry_return_strong", 31744, C2207521BLf.class, c2207521BLf);
        if (c2207521BLf2 != null) {
            return c2207521BLf2;
        }
        return c2207521BLf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2207571BLk c2207571BLk = C2EntryRoundQuitExp.LIZ;
        C2207571BLk c2207571BLk2 = (C2207571BLk) aBManager.getValueSafely(true, "c2_entry_new_strategy_v3", 31744, C2207571BLk.class, c2207571BLk);
        if (c2207571BLk2 != null) {
            return c2207571BLk2;
        }
        return c2207571BLk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_feed_switch_preview_entry", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_feed_switch_preview_entry", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BIE c1bie = C2HomePageLongPressConditionGuideExp.LIZ;
        C1BIE c1bie2 = (C1BIE) aBManager.getValueSafely(true, "homepage_long_press_condition_guide", 31744, C1BIE.class, c1bie);
        if (c1bie2 != null) {
            return c1bie2;
        }
        return c1bie;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_homepage_tab_click_settings_btn_config", 31744, 0);
        Lazy lazy = C2HomepageTabClickSettingsBtnExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_rec_nita_preload_view", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_only_hide_select_btn_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2207051BJk c2207051BJk = C2PinchEntranceConfigExp.LIZ;
        C2207051BJk c2207051BJk2 = (C2207051BJk) aBManager.getValueSafely(true, "c2_pinch_entrance_config", 31744, C2207051BJk.class, c2207051BJk);
        if (c2207051BJk2 != null) {
            return c2207051BJk2;
        }
        return c2207051BJk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_pinch_entrance_crash_fix", 31744, 1);
        Lazy lazy = C2PinchEntranceCrashFixExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_pinch_to_single_fallback", 31744, 1);
        Lazy lazy = C2PinchToSingleFallbackExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_pinch_touch_interceptor_fallback", 31744, 0);
        Lazy lazy = C2PinchTouchInterceptorFallbackExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_pinch_view_inflate_opt", 31744, 0);
        Lazy lazy = C2PinchViewInflateOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BJ6 c1bj6 = C2PreviewBoostExp.LIZ;
        C1BJ6 c1bj62 = (C1BJ6) aBManager.getValueSafely(true, "c2_preview_boost", 31744, C1BJ6.class, c1bj6);
        if (c1bj62 != null) {
            return c1bj62;
        }
        return c1bj6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_preview_direct_enter_detail_page", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_preview_small_window_without_refresh", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_prf_monitor_inject", 31744, 0);
        Lazy lazy = C2PrfMonitorInjectExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2rec_action_panel_back_opt", 31744, 0);
        Lazy lazy = C2RecActionPanelBackOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_rec_bottom_btn_long_click", 31744, 1);
        Lazy lazy = C2RecBackBtnLongClickExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1B8L c1b8l = C2RecDiskCacheCountExp.LIZ;
        C1B8L c1b8l2 = (C1B8L) aBManager.getValueSafely(true, "c2rec_old_cache_num_opt", 31744, C1B8L.class, c1b8l);
        if (c1b8l2 == null) {
            C1B8L c1b8l3 = C2RecDiskCacheCountExp.LIZ;
            return c1b8l;
        }
        return c1b8l2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_rec_fast_refresh_opt", 31744, 0);
        Lazy lazy = C2RecFastRefreshOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2rec_preload_api_disk_img", 31744, 0);
        Lazy lazy = C2RecPreApiDiskImgExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2206391BGw c2206391BGw = C2RecPreloadApiSaveDiskExp.LIZ;
        C2206391BGw c2206391BGw2 = (C2206391BGw) aBManager.getValueSafely(true, "c2rec_preload_api_save_disk_exp_v2", 31744, C2206391BGw.class, c2206391BGw);
        if (c2206391BGw2 == null) {
            C2206391BGw c2206391BGw3 = C2RecPreloadApiSaveDiskExp.LIZ;
            return c2206391BGw;
        }
        return c2206391BGw2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BLT c1blt = C2RecommendEntryWeakAB.LIZ;
        C1BLT c1blt2 = (C1BLT) aBManager.getValueSafely(true, "c2_recommend_entry_weak_ab", 31744, C1BLT.class, c1blt);
        if (c1blt2 != null) {
            return c1blt2;
        }
        return c1blt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_recommend_feed_entry_disable_hard_ad", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BMC c1bmc = C2RecommendNewEntryLongPressDragExp.LIZ;
        C1BMC c1bmc2 = (C1BMC) aBManager.getValueSafely(true, "c2_recommend_new_entry_drag_after_long_presses", 31744, C1BMC.class, c1bmc);
        if (c1bmc2 == null) {
            C1BMC c1bmc3 = C2RecommendNewEntryLongPressDragExp.LIZ;
            return c1bmc;
        }
        return c1bmc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_replace_recommend_tab_nita_view", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_single_to_double_top_view_fix_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BHZ c1bhz = C2SwitchDirectlySnackBarExp.LIZ;
        C1BHZ c1bhz2 = (C1BHZ) aBManager.getValueSafely(true, "c2_show_snackbar_config", 31744, C1BHZ.class, c1bhz);
        if (c1bhz2 != null) {
            return c1bhz2;
        }
        return c1bhz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Double.valueOf(SettingsManager.getInstance().getDoubleValue("switch_prevent_duration", 300.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_video_surface_opt", 31744, 0);
        Lazy lazy = C2VideoSurfaceOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BK5 c1bk5 = C2LandingOptimizeExp.LIZ;
        C1BK5 c1bk52 = (C1BK5) aBManager.getValueSafely(true, "c2_landing_optimize_ab", 31744, C1BK5.class, c1bk5);
        if (c1bk52 != null) {
            return c1bk52;
        }
        return c1bk5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if (C2TopHeaderRefactor.LIZIZ().LJIIIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if (!C2RecommendFeedNewEntryExp.LIZ() && !C2DisableButtonFoldExp.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2PageDeprecatedService.class, false);
        if (serviceFromMap != null) {
            return (IC2PageDeprecatedService) serviceFromMap;
        }
        return C2PageDeprecatedServiceImpl.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDspLargeFontHelper.class, false);
        if (serviceFromMap != null) {
            return (IDspLargeFontHelper) serviceFromMap;
        }
        return DspLargeFontHelper.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699110RNq(new PointF(0.0f, 0.25f), new PointF(0.7f, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new InterpolatorC699110RNq(new PointF(0.0f, 0.6f), new PointF(0.7f, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (MainTitleTagStyle) C2191661AjJ.LIZ().LJIIL(get$arr$(220), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (MainTitleTagStyle) C2191661AjJ.LIZ().LJIILJJIL(null, get$arr$(221));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchPhotosDetailConfig.Config config = SearchPhotosDetailConfig.LIZ;
        SearchPhotosDetailConfig.Config config2 = (SearchPhotosDetailConfig.Config) settingsManager.getValueSafely("AWEPhotosDetailSearchConfig", SearchPhotosDetailConfig.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SearchPhotosDetailDefault.Config config = SearchPhotosDetailDefault.LIZ;
        SearchPhotosDetailConfig.Icon miniPageTopIcon = ((SearchPhotosDetailDefault.Config) SearchPhotosDetailDefault.LIZIZ.getValue()).getMiniPageTopIcon();
        if (miniPageTopIcon == null) {
            return new SearchPhotosDetailConfig.Icon(false, false);
        }
        return miniPageTopIcon;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2196061AqP c2196061AqP = C2196811Arc.LIZ;
        C2196061AqP c2196061AqP2 = (C2196061AqP) SettingsManager.getInstance().getValueSafely("music_guide_use_luna_config", C2196061AqP.class, null);
        if (c2196061AqP2 == null) {
            return C2196811Arc.LIZ;
        }
        return c2196061AqP2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2192931AlM c2192931AlM = MusicRouteTraceConfig.LIZ;
        C2192931AlM c2192931AlM2 = (C2192931AlM) settingsManager.getValueSafely("music_route_trace_config", C2192931AlM.class, c2192931AlM);
        if (c2192931AlM2 == null) {
            C2192931AlM c2192931AlM3 = MusicRouteTraceConfig.LIZ;
            return c2192931AlM;
        }
        return c2192931AlM2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchPhotosDetailDefault.Config config = SearchPhotosDetailDefault.LIZ;
        SearchPhotosDetailDefault.Config config2 = (SearchPhotosDetailDefault.Config) settingsManager.getValueSafely("AWEPhotosDetailSearchDefault", SearchPhotosDetailDefault.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_recommend_resume_play_inversion", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BHU c1bhu = C2RecSyncFrameStateOptExp.LIZ;
        C1BHU c1bhu2 = (C1BHU) aBManager.getValueSafely(true, "c2_rec_sync_frame_state_opt", 31744, C1BHU.class, c1bhu);
        if (c1bhu2 != null) {
            return c1bhu2;
        }
        return c1bhu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_preview_switch_directly_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pinch_to_c2_feed_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hp_bottom_click_delay_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2HomeBackgroundStrategyConfig c2HomeBackgroundStrategyConfig = C2HomeBackgroundStrategyExp.LIZ;
        C2HomeBackgroundStrategyConfig c2HomeBackgroundStrategyConfig2 = (C2HomeBackgroundStrategyConfig) aBManager.getValueSafely(true, "c2_home_background_strategy", 31744, C2HomeBackgroundStrategyConfig.class, c2HomeBackgroundStrategyConfig);
        if (c2HomeBackgroundStrategyConfig2 != null) {
            return c2HomeBackgroundStrategyConfig2;
        }
        return c2HomeBackgroundStrategyConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2132208Gv c2132208Gv = C2RecFeedBackStrategy.LIZ;
        C2132208Gv c2132208Gv2 = (C2132208Gv) aBManager.getValueSafely(true, "c2rec_feed_back_strategy", 31744, C2132208Gv.class, c2132208Gv);
        if (c2132208Gv2 == null) {
            C2132208Gv c2132208Gv3 = C2RecFeedBackStrategy.LIZ;
            return c2132208Gv;
        }
        return c2132208Gv2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_fix_main_fragment_viewpager_null", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_vp_bottom_tab_color_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "image_crop_by_text", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "preload_homepage_pizza_config_delay_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2205691BEe c2205691BEe = DPPDetailAnimReplaceExp.LIZ;
        C2205691BEe c2205691BEe2 = (C2205691BEe) aBManager.getValueSafely(true, "dpp_detail_anim_replace_exp", 31744, C2205691BEe.class, c2205691BEe);
        if (c2205691BEe2 != null) {
            return c2205691BEe2;
        }
        return c2205691BEe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IC2CardService.LIZ.getClass();
        return IC2CardService.Companion.LIZ().LJII(new InterfaceC2204751BAo() { // from class: X.1BBA
            @Override // X.InterfaceC2204751BAo
            public final boolean LIZIZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            @Override // X.InterfaceC2204751BAo
            public final String getCardType() {
                return "relate_recommend_long_video";
            }

            @Override // X.InterfaceC2204751BAo
            public final boolean isFullSpan() {
                return false;
            }

            @Override // X.InterfaceC2204751BAo
            public final String LIZ() {
                return "base_card";
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IC2CardService.LIZ.getClass();
        return IC2CardService.Companion.LIZ().LJII(new InterfaceC2204751BAo() { // from class: X.1BBB
            @Override // X.InterfaceC2204751BAo
            public final boolean LIZIZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            @Override // X.InterfaceC2204751BAo
            public final String getCardType() {
                return "relate_recommend_playlet";
            }

            @Override // X.InterfaceC2204751BAo
            public final boolean isFullSpan() {
                return false;
            }

            @Override // X.InterfaceC2204751BAo
            public final String LIZ() {
                return "base_card";
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "recommend_inner_replace", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "dpp_new_card_show_mob", 31744, 1);
        Lazy lazy = DPPC2FeedNewShowMobExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        TouchOptConfig touchOptConfig = C2InteractiveEntryTouchOpt.LIZ;
        TouchOptConfig touchOptConfig2 = (TouchOptConfig) aBManager.getValueSafely(true, "c2_interactive_entry_touch_opt", 31744, TouchOptConfig.class, touchOptConfig);
        if (touchOptConfig2 != null) {
            return touchOptConfig2;
        }
        return touchOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "common_interactive_touch_mob", 31744, 0);
        Lazy lazy = CommonInteractiveTouchMobExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if (BootLandingServiceImpl.LJIIIZ().LIZLLL() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return (FeelGoodApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://api.doupay.com").build().create(FeelGoodApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        String str = C2185081AWx.LIZ;
        return (RedPacketApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C2185081AWx.LIZ).build().create(RedPacketApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return (VideoRedPacketApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(VideoRedPacketApi.Companion.LIZIZ).build().create(VideoRedPacketApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", new JSONArray().put(IRelatedInfoManager$Scene.PROMOTION_LIST.getValue()));
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_adapt_big_font_mode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_back_press_anim_opt", 31744, 0);
        Lazy lazy = C2BackPressAnimOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C1BS8 c1bs8 = C1BS7.LIZ;
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = HomeLeftSlideExp.LIZ;
        return c1bs8.LIZIZ((C1112070ew6) aBManager.getValueSafely(true, "hp_left_slide_to_user_page_config", 31744, C1112070ew6.class, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$314(kotlin.jvm.internal.AFLambdaS344S0000000_46 r1) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.experiment.HomeLeftSlideExp.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0ew6 r0 = (X.C1112070ew6) r0
            if (r0 == 0) goto L16
            boolean r1 = r0.LJFF()
            r0 = 1
            if (r1 != r0) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS344S0000000_46.invoke$314(kotlin.jvm.internal.AFLambdaS344S0000000_46):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = HomePageShadowConfigExp.LIZ;
        return (C2179111A9y) aBManager.getValueSafely(true, "hp_top_bar_mask_whitelist", 31744, C2179111A9y.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hp_tab_lego_task_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_mango_activity_tab_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_edit_panel_style_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_drag_end_adsorb_to_right_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_tab_fragment_duplicate_add_check", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = HpTopTabChangeShadowColorExp.LIZ;
        C0CZ8 c0cz8 = (C0CZ8) aBManager.getValueSafely(true, "hp_top_tab_too_bright_opt_config", 31744, C0CZ8.class, null);
        if (c0cz8 != null && c0cz8.LIZ()) {
            return c0cz8;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_default_tab_recommend_to_container", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_account_switch_hot_switch_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_replace_get_main_activity_method_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_visible_tab_show_badge", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mr_forbid_reuse_show_track", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IDefaultHomeDataFactory iDefaultHomeDataFactoryLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDefaultHomeDataFactory.class, false);
        if (serviceFromMap != null) {
            iDefaultHomeDataFactoryLIZ = (IDefaultHomeDataFactory) serviceFromMap;
        } else {
            iDefaultHomeDataFactoryLIZ = DefaultHomeDataFactoryDefaultImpl.LIZ();
        }
        return iDefaultHomeDataFactoryLIZ.getDataSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IHomeTabDataVerifyFactory iHomeTabDataVerifyFactoryLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeTabDataVerifyFactory.class, false);
        if (serviceFromMap != null) {
            iHomeTabDataVerifyFactoryLIZJ = (IHomeTabDataVerifyFactory) serviceFromMap;
        } else {
            iHomeTabDataVerifyFactoryLIZJ = DefaultHomeTabDataVerifyFactoryImpl.LIZJ();
        }
        return iHomeTabDataVerifyFactoryLIZJ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IHomeTabDataVerifyFactory iHomeTabDataVerifyFactoryLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeTabDataVerifyFactory.class, false);
        if (serviceFromMap != null) {
            iHomeTabDataVerifyFactoryLIZJ = (IHomeTabDataVerifyFactory) serviceFromMap;
        } else {
            iHomeTabDataVerifyFactoryLIZJ = DefaultHomeTabDataVerifyFactoryImpl.LIZJ();
        }
        return iHomeTabDataVerifyFactoryLIZJ.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C0UUF c0uuf = (C0UUF) ABManager.getInstance().getValueSafely(true, "hp_biz_enter_track_replace_config", 31744, C0UUF.class, MainPageMobUnifyExp.LIZIZ);
        if (c0uuf == null) {
            return new C0UUF(false, null);
        }
        return c0uuf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        System.nanoTime();
        Set services = ServiceManager.get().getServices(ISpecialContentViewModify.class);
        Intrinsics.checkExpressionValueIsNotNull(services, "ServiceManager.get().getServices(T::class.java)");
        List list = CollectionsKt___CollectionsKt.toList(services);
        System.nanoTime();
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BUN c1bun = MsgReachTakeoverBadgeHideInFrameworkAB.LIZ;
        C1BUN c1bun2 = (C1BUN) aBManager.getValueSafely(true, "message_reach_takeover_badge_hide_in_framework", 31744, C1BUN.class, c1bun);
        if (c1bun2 != null) {
            return c1bun2;
        }
        return c1bun;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hts_live_sdk_live_show_fix", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hotspot_memory_leak_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "hotspot_channel_clean_optimize", 31744, 1);
        Lazy lazy = HotSpotChannelCleanAB.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "hotspot_skylight_prefetch_event", 31744, 0);
        Lazy lazy = HotSpotSkylightPrefetchEventAB.LIZ;
        if (intValue != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        if (C579910Mi2.LIZLLL()) {
            return new DspMusicLunaInstance();
        }
        return new DspMusicInstance() { // from class: X.1Apb
            public IMusicListPlayerController LIZJ;
            public boolean LIZLLL;

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final boolean LIZLLL() {
                return this.LIZLLL;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LJFF() {
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null) {
                    iMusicListPlayerController.LJIIZILJ();
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LJII() {
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null) {
                    iMusicListPlayerController.pause();
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LJIIJ() {
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null) {
                    iMusicListPlayerController.resume();
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LJIIJJI() {
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null) {
                    iMusicListPlayerController.stop();
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final C2194581Ao1 LIZIZ() {
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null) {
                    return iMusicListPlayerController.getCurrent();
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LJ() {
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null) {
                    iMusicListPlayerController.LJIJI();
                }
                IMusicListPlayerController iMusicListPlayerController2 = this.LIZJ;
                if (iMusicListPlayerController2 != null) {
                    iMusicListPlayerController2.LJJIIJZLJL();
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LJIIIIZZ() {
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null) {
                    iMusicListPlayerController.detach();
                }
                this.LIZLLL = false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LIZ(C1363780lU5 listener) {
                String nameSpace;
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null && (nameSpace = iMusicListPlayerController.getNameSpace()) != null) {
                    ServiceCenter.LIZ.getClass();
                    InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, nameSpace);
                    if (interfaceC2194161AnL != null) {
                        interfaceC2194161AnL.LJJJJI(listener);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LJIIIZ(C1363780lU5 listener) {
                String nameSpace;
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null && (nameSpace = iMusicListPlayerController.getNameSpace()) != null) {
                    ServiceCenter.LIZ.getClass();
                    InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, nameSpace);
                    if (interfaceC2194161AnL != null) {
                        interfaceC2194161AnL.LJJJJZ(listener);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LIZJ(boolean z) {
                String nameSpace;
                IMusicListPlayerController iMusicListPlayerControllerCreateMusicServiceImpl$default = IMusicListPlayerControllerProvider.DefaultImpls.createMusicServiceImpl$default(MusicServicePlayerControllerProvider.LIZLLL(), false, false, 3, null);
                this.LIZJ = iMusicListPlayerControllerCreateMusicServiceImpl$default;
                if (iMusicListPlayerControllerCreateMusicServiceImpl$default != null) {
                    IMusicListPlayerController.DefaultImpls.attach$default(iMusicListPlayerControllerCreateMusicServiceImpl$default, new C1337660knx(1, "chat"), null, 2, null);
                }
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null) {
                    iMusicListPlayerController.LJIJI();
                }
                IMusicListPlayerController iMusicListPlayerController2 = this.LIZJ;
                if (iMusicListPlayerController2 != null) {
                    iMusicListPlayerController2.LJJIIJZLJL();
                }
                IMusicListPlayerController iMusicListPlayerController3 = this.LIZJ;
                if (iMusicListPlayerController3 != null) {
                    iMusicListPlayerController3.LJFF(CollectionsKt__CollectionsKt.emptyList());
                }
                IMusicListPlayerController iMusicListPlayerController4 = this.LIZJ;
                if (iMusicListPlayerController4 != null && (nameSpace = iMusicListPlayerController4.getNameSpace()) != null) {
                    DspMusicInstance.LIZIZ = nameSpace;
                }
                this.LIZLLL = true;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
            public final void LJI(int i, String mediaId, boolean z) {
                String nameSpace;
                Intrinsics.checkNotNullParameter(mediaId, "mediaId");
                RequestParam requestParam = new RequestParam();
                requestParam.buildMusicId(mediaId);
                requestParam.buildRequestType(RequestType.MusicDetail);
                requestParam.buildScene(2);
                requestParam.buildRequestMusicQueueName("im");
                MobParam mobParam = new MobParam();
                mobParam.buildPageName("chat");
                mobParam.buildEnterFrom("chat");
                mobParam.buildActionSheetName("im");
                PageParam pageParam = new PageParam();
                pageParam.buildPageTitle("音乐");
                pageParam.buildDisableDeleteBtnQueueName("im");
                pageParam.buildEnableShoot(false);
                pageParam.buildStopWhenExit(z);
                pageParam.buildEnablePreload(false);
                pageParam.buildReleaseWhenExit(false);
                pageParam.enableSyncPreload(true);
                pageParam.buildEnablePlayModeSwitch(false);
                pageParam.buildPlayMode(PlayMode.SINGLE_LOOP);
                DspParam.CREATOR.getClass();
                C2193291Alw c2193291Alw = new C2193291Alw();
                c2193291Alw.LIZ(mobParam);
                c2193291Alw.LIZJ(requestParam);
                c2193291Alw.LIZIZ(pageParam);
                DspParam dspParam = new DspParam(c2193291Alw);
                IDspHelper iDspHelper = (IDspHelper) this.LIZ.getValue();
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                IMusicListPlayerController iMusicListPlayerController = this.LIZJ;
                if (iMusicListPlayerController != null) {
                    nameSpace = iMusicListPlayerController.getNameSpace();
                } else {
                    nameSpace = null;
                }
                IDspHelper.DefaultImpls.openDspPlayPage$default(iDspHelper, applicationContext, nameSpace, null, null, dspParam, false, 32, null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return (CloneXVirtualAvatarSettingsModel) SettingsManager.getInstance().getValueSafely("clonex_virtual_avatar_configs", CloneXVirtualAvatarSettingsModel.class, CloneXVirtualAvatarSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BT1 c1bt1 = ExitBackToastTimeAdjustConfig.LIZ;
        C1BT1 c1bt12 = (C1BT1) aBManager.getValueSafely(true, "exit_back_toast_time_adjust_config", 31744, C1BT1.class, c1bt1);
        if (c1bt12 == null) {
            C1BT1 c1bt13 = ExitBackToastTimeAdjustConfig.LIZ;
            return c1bt1;
        }
        return c1bt12;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "hp_fix_toptab_pagechange_from_tetris", 31744, 0);
        Lazy lazy = HpFixTopTabPageSelectedFromTetris.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (MainTitleTagStyle) C2191661AjJ.LIZ().LJIIL(get$arr$(377), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (MainTitleTagStyle) C2191661AjJ.LIZ().LJIILJJIL(null, get$arr$(378));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        if (((Boolean) MiniLunaCommerceV2.LIZ.getValue()).booleanValue()) {
            return new C2194911AoY();
        }
        return new VipRefresherV1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new GetMySubscriptionsResponse(VipRefresherV1.k.getValue(), null, null, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new SubsInfo(null, 0L, false, null, null, false, null, false, new ArrayList(), null, null, null, null, null, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ExecutorService backgroundExecutor = ThreadPoolHelper.getBackgroundExecutor();
        Intrinsics.checkNotNullExpressionValue(backgroundExecutor, "getBackgroundExecutor(...)");
        return new C1BHO(new C1BHS(backgroundExecutor, "InnerAnimAsyncOpt"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mini_luna_commerce_on", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2193791Amk c2193791Amk = MiniLunaCommerceConfig.LIZ;
        C2193791Amk c2193791Amk2 = (C2193791Amk) settingsManager.getValueSafely("mini_luna_commerce_config", C2193791Amk.class, c2193791Amk);
        if (c2193791Amk2 == null) {
            C2193791Amk c2193791Amk3 = MiniLunaCommerceConfig.LIZ;
            return c2193791Amk;
        }
        return c2193791Amk2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (String) C2191661AjJ.LIZ().LJIIL(get$arr$(402), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (String) C2191661AjJ.LIZ().LJIILJJIL(null, get$arr$(403));
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(C1900440zRf.LIZ(R.color.__res_0x7f061589, null));
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(C1900440zRf.LIZ(R.color.white, null));
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (MLChannelPlacerRevisitVideoExp.LIZIZ().LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (MLChannelPlacerRevisitVideoExp.LIZIZ().LIZLLL() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1B4A c1b4a = MLChannelPlacerRevisitVideoExp.LIZ;
        C1B4A c1b4a2 = (C1B4A) aBManager.getValueSafely(true, "medium_chan_placer_revisit_video", 31744, C1B4A.class, c1b4a);
        if (c1b4a2 == null) {
            C1B4A c1b4a3 = MLChannelPlacerRevisitVideoExp.LIZ;
            return c1b4a;
        }
        return c1b4a2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "channel_history_entrance_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2203321B5b c2203321B5b = MLVideoDynamicInsertConfig.LIZ;
        C2203321B5b c2203321B5b2 = (C2203321B5b) aBManager.getValueSafely(false, "homepage_medium_video_dynamic_insert_config", 31744, C2203321B5b.class, c2203321B5b);
        if (c2203321B5b2 != null) {
            return c2203321B5b2;
        }
        return c2203321B5b;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        if (C1B5V.LIZLLL != null) {
            C1B5V.LIZIZ = true;
            C1B5V.LIZ(CancelReason.AVOIDANCE);
            C21331418Td.LIZIZ("has other insert, abort dynamic insert request");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NewUserDidInsertDataCreator());
        arrayList.add(new InnerActionInsertDataCreator());
        arrayList.add(new PublishInsertDataCreator());
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return new PriorityBlockingQueue(InsertType.values().length, new AComparatorS820S0100000_44(AFLambdaS460S0000000_46.get$arr$(7), 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        MLChannelLongPressPanelConfig mLChannelLongPressPanelConfig = MLChannelLongPressPanelAB.LIZ;
        MLChannelLongPressPanelConfig mLChannelLongPressPanelConfig2 = (MLChannelLongPressPanelConfig) aBManager.getValueSafely(true, "ml_channel_longpress_panel_config", 31744, MLChannelLongPressPanelConfig.class, mLChannelLongPressPanelConfig);
        if (mLChannelLongPressPanelConfig2 != null) {
            return mLChannelLongPressPanelConfig2;
        }
        return mLChannelLongPressPanelConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        AppContextManager.INSTANCE.getApplicationContext();
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1B40 c1b40 = CacheSetting.LIZ;
        C1B40 c1b402 = (C1B40) settingsManager.getValueSafely("homepage_mediumvideo_cache_config", C1B40.class, c1b40);
        if (c1b402 == null) {
            C1B40 c1b403 = CacheSetting.LIZ;
            return c1b40;
        }
        return c1b402;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1B4P c1b4p = MLBannerCoverPreloadExp.LIZ;
        C1B4P c1b4p2 = (C1B4P) aBManager.getValueSafely(true, "ml_banner_cover_preload", 31744, C1B4P.class, c1b4p);
        if (c1b4p2 == null) {
            C1B4P c1b4p3 = MLBannerCoverPreloadExp.LIZ;
            return c1b4p;
        }
        return c1b4p2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ml_channel_c2feed_attach_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ml_first_card_preload_cache_path_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1B6U c1b6u = MLScrollPreloadAllCardVideoConfigExperiments.LIZ;
        C1B6U c1b6u2 = (C1B6U) aBManager.getValueSafely(true, "ml_scroll_preload_all_card_video_config", 31744, C1B6U.class, c1b6u);
        if (c1b6u2 == null) {
            C1B6U c1b6u3 = MLScrollPreloadAllCardVideoConfigExperiments.LIZ;
            return c1b6u;
        }
        return c1b6u2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ml_scroll_preload_all_card_video", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2203811B6y c2203811B6y = MLVBannerListExp.LIZ;
        C2203811B6y c2203811B6y2 = (C2203811B6y) aBManager.getValueSafely(true, "ml_video_banner_list", 31744, C2203811B6y.class, c2203811B6y);
        if (c2203811B6y2 == null) {
            C2203811B6y c2203811B6y3 = MLVBannerListExp.LIZ;
            return c2203811B6y;
        }
        return c2203811B6y2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pad_channel_cover_experiment", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2203261B4v c2203261B4v = PageLayoutSetting.LIZ;
        C2203261B4v c2203261B4v2 = (C2203261B4v) aBManager.getValueSafely(true, "homepage_mediumvideo_card_layout", 31744, C2203261B4v.class, c2203261B4v);
        if (c2203261B4v2 == null) {
            C2203261B4v c2203261B4v3 = PageLayoutSetting.LIZ;
            return c2203261B4v;
        }
        return c2203261B4v2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1B7G c1b7g = PreloadSetting.LIZ;
        C1B7G c1b7g2 = (C1B7G) settingsManager.getValueSafely("homepage_mediumvideo_preload_settings", C1B7G.class, c1b7g);
        if (c1b7g2 == null) {
            C1B7G c1b7g3 = PreloadSetting.LIZ;
            return c1b7g;
        }
        return c1b7g2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cache_process_type_logic_move", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2202901B3l c2202901B3l = RefreshOptSetting.LIZ;
        C2202901B3l c2202901B3l2 = (C2202901B3l) settingsManager.getValueSafely("homepage_mediumvideo_refresh_config", C2202901B3l.class, c2202901B3l);
        if (c2202901B3l2 == null) {
            C2202901B3l c2202901B3l3 = RefreshOptSetting.LIZ;
            return c2202901B3l;
        }
        return c2202901B3l2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Boolean boolLIZ = RefreshOptSetting.LIZ().LIZ();
        boolean z = false;
        if (boolLIZ != null && boolLIZ.booleanValue() && !PageLayoutSetting.LIZJ()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
        C1B6H c1b6h = FirstScreenCoverDisplayManager.LJ;
        if (c1b6h != null) {
            c1b6h.LIZ();
        }
        C1B6H c1b6h2 = FirstScreenCoverDisplayManager.LJFF;
        if (c1b6h2 != null) {
            c1b6h2.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        int iLJIJ;
        if (PageLayoutSetting.LIZ()) {
            iLJIJ = 8;
        } else {
            iLJIJ = PreloadSetting.LIZ().LJIJ();
        }
        return Integer.valueOf(iLJIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        String str = HomePageScreenUtils.LIZ;
        boolean z = false;
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "huawei", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "honor", false, 2, (Object) null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        int iLIZ = PageLayoutSetting.LIZLLL().LIZ();
        if (iLIZ != 3 && iLIZ != 4) {
            return LayoutConfig.Alignment.GRID;
        }
        return LayoutConfig.Alignment.WATER_FALL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.InitStyle] */
    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = InitStyle.SKELETON;
        }
        return (InitStyle) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        int i = 2;
        if (PageLayoutSetting.LIZLLL().LIZ() == 2) {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(((C1B7Y) MLChannelFeedFastLoadMoreOpt.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Long.valueOf(((C1B7Y) MLChannelFeedFastLoadMoreOpt.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        String str = HomePageScreenUtils.LIZ;
        boolean z = false;
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "oppo", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "realme", false, 2, (Object) null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(((C1B7Y) MLChannelFeedFastLoadMoreOpt.LIZIZ.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QReducerDelegate[]{C2208091BNk.LIZ, C2208081BNj.LIZ});
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        int iLIZLLL = LargeScreenCommonExperiment.LIZ().LIZLLL();
        Lazy lazy = FoldProfilePageOptExperiment.LIZ;
        if (iLIZLLL == -1) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (IPadCommonServiceDelegate.INSTANCE.LJFF()) {
                iLIZLLL = 1;
            } else {
                iLIZLLL = 0;
            }
        }
        return Integer.valueOf(iLIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C13KS c13ks = PadJXOutFlowDrop3ExperimentV2.LIZ;
        C13KS c13ks2 = (C13KS) aBManager.getValueSafely(true, "pad_jx_outer_drop3_v2", 31744, C13KS.class, c13ks);
        if (c13ks2 != null) {
            return c13ks2;
        }
        return c13ks;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C814970VrI c814970VrI = PadJXOutFlowRequestCountExperiment.LIZ;
        C814970VrI c814970VrI2 = (C814970VrI) aBManager.getValueSafely(true, "pad_jx_out_flow_request_count", 31744, C814970VrI.class, c814970VrI);
        if (c814970VrI2 != null) {
            return c814970VrI2;
        }
        return c814970VrI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        List<BaseComponentGroup<? extends ViewModel>> listLJII;
        IHomepageComplexService iHomepageComplexServiceLIZ = HomepageComplexServiceImpl.LIZ();
        if (iHomepageComplexServiceLIZ == null || (listLJII = iHomepageComplexServiceLIZ.LJII()) == null) {
            return null;
        }
        new C21635019ez(listLJII).LJI(State.ON_RESUME, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        int i;
        if (PadSmallBreakPointOptExperiment.LIZ() != 1 && PadSmallBreakPointOptExperiment.LIZ() != 3) {
            i = 600;
        } else {
            i = 704;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMFPageService.class, false);
        if (serviceFromMap != null) {
            return (IMFPageService) serviceFromMap;
        }
        return MFPageServiceImpl.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_tab_default_style", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "disable_mini_diversion", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2202021B0b c2202021B0b = PlayletTabSingleFirstFrameOptExperiment.LIZ;
        C2202021B0b c2202021B0b2 = (C2202021B0b) aBManager.getValueSafely(true, "playlet_single_tab_first_frame_opt_exp", 31744, C2202021B0b.class, c2202021B0b);
        if (c2202021B0b2 != null) {
            return c2202021B0b2;
        }
        return c2202021B0b;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1B2U c1b2u = PlayletCustomPushSetting.LIZ;
        C1B2U c1b2u2 = (C1B2U) settingsManager.getValueSafely("playlet_custom_push_setting", C1B2U.class, c1b2u);
        if (c1b2u2 != null) {
            return c1b2u2;
        }
        return c1b2u;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_page_status_bar_immersive", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mini_start_from_chorus", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PlayletTabColdStartPreloadConfig playletTabColdStartPreloadConfig = PlayletTabColdStartFetchExp.LIZ;
        PlayletTabColdStartPreloadConfig playletTabColdStartPreloadConfig2 = (PlayletTabColdStartPreloadConfig) settingsManager.getValueSafely("playlet_tab_preload_config", PlayletTabColdStartPreloadConfig.class, playletTabColdStartPreloadConfig);
        if (playletTabColdStartPreloadConfig2 == null) {
            PlayletTabColdStartPreloadConfig playletTabColdStartPreloadConfig3 = PlayletTabColdStartFetchExp.LIZ;
            return playletTabColdStartPreloadConfig;
        }
        return playletTabColdStartPreloadConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        MusicServiceController musicServiceController = new MusicServiceController(0);
        musicServiceController.LJIIJJI = false;
        PlayMode playMode = PlayMode.SEQUENCE;
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        musicServiceController.LJIILIIL = playMode;
        return musicServiceController;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Lazy lazy = HomePageUIConfigExp.LIZ;
        final C969530bEC c969530bEC = (C969530bEC) HomePageUIConfigExp.LIZLLL.getValue();
        if (c969530bEC != null) {
            return new IHomePageUIConfigProcessor(c969530bEC) { // from class: X.1FK8
                public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                public C969530bEC LIZ;
                public float LIZIZ;

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final boolean W3() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float d4() {
                    return 32.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final boolean y4() {
                    return true;
                }

                public final C1FK9 LIZIZ() {
                    LJIILIIL();
                    return this.LIZ.LIZ();
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final int A4() {
                    LJIILIIL();
                    Integer num = (Integer) HomePageUIConfigExp.LJ.getValue();
                    if (num != null) {
                        return num.intValue();
                    }
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float D3() {
                    Float fLIZ;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLIZ = c1fkbLJIIL.LIZ()) != null) {
                        return fLIZ.floatValue();
                    }
                    return 9.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float D4() {
                    Float fLJIIIIZZ;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLJIIIIZZ = c1fkbLJIIL.LJIIIIZZ()) != null) {
                        return fLJIIIIZZ.floatValue();
                    }
                    return 17.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float E3() {
                    Float fLJIJ;
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (fLJIJ = c1fk9LIZIZ.LJIJ()) != null) {
                        return fLJIJ.floatValue();
                    }
                    return this.LIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float G3() {
                    Float fLJI;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLJI = c1fkbLJIIL.LJI()) != null) {
                        return fLJI.floatValue();
                    }
                    return 24.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float G4() {
                    Float fLJIIJJI;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLJIIJJI = c1fkbLJIIL.LJIIJJI()) != null) {
                        return fLJIIJJI.floatValue();
                    }
                    return 6.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float H3() {
                    Float fLJIJJ;
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (fLJIJJ = c1fk9LIZIZ.LJIJJ()) != null) {
                        return fLJIJJ.floatValue();
                    }
                    return 4.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float I3() {
                    Float fLIZLLL;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLIZLLL = c1fkbLJIIL.LIZLLL()) != null) {
                        return fLIZLLL.floatValue();
                    }
                    return 26.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float J4() {
                    Float fLJIILJJIL;
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (fLJIILJJIL = c1fk9LIZIZ.LJIILJJIL()) != null) {
                        return fLJIILJJIL.floatValue();
                    }
                    return 4.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float K3() {
                    Float fLIZIZ;
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (fLIZIZ = c1fk9LIZIZ.LIZIZ()) != null) {
                        return fLIZIZ.floatValue();
                    }
                    return -1.0f;
                }

                public final float LIZ() {
                    Float fLJIILL;
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (fLJIILL = c1fk9LIZIZ.LJIILL()) != null) {
                        return fLJIILL.floatValue();
                    }
                    return 18.0f;
                }

                public final List<C2309121FJz> LIZJ() {
                    C964040b5L c964040b5LLJI;
                    LJIILIIL();
                    C969540bED c969540bEDLIZJ = this.LIZ.LIZJ();
                    if (c969540bEDLIZJ != null && (c964040b5LLJI = c969540bEDLIZJ.LJI()) != null) {
                        return c964040b5LLJI.LIZ();
                    }
                    return null;
                }

                public final List<C2309121FJz> LJ() {
                    C964040b5L c964040b5LLJI;
                    LJIILIIL();
                    C969540bED c969540bEDLIZJ = this.LIZ.LIZJ();
                    if (c969540bEDLIZJ != null && (c964040b5LLJI = c969540bEDLIZJ.LJI()) != null) {
                        return c964040b5LLJI.LIZIZ();
                    }
                    return null;
                }

                public final float LJI() {
                    Float fLJFF;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLJFF = c1fkaLJIIIIZZ.LJFF()) != null) {
                        return fLJFF.floatValue();
                    }
                    return 10.0f;
                }

                public final float LJII() {
                    Float fLJIIIIZZ;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLJIIIIZZ = c1fkaLJIIIIZZ.LJIIIIZZ()) != null) {
                        return fLJIIIIZZ.floatValue();
                    }
                    return 8.0f;
                }

                public final C1FKA LJIIIIZZ() {
                    LJIILIIL();
                    C969540bED c969540bEDLIZJ = this.LIZ.LIZJ();
                    if (c969540bEDLIZJ != null) {
                        return c969540bEDLIZJ.LIZLLL();
                    }
                    return null;
                }

                public final C1FKB LJIIL() {
                    LJIILIIL();
                    C969540bED c969540bEDLIZJ = this.LIZ.LIZJ();
                    if (c969540bEDLIZJ != null) {
                        return c969540bEDLIZJ.LJ();
                    }
                    return null;
                }

                public final void LJIILIIL() {
                    float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(LargeFontModeService.LIZ().getCurrentFontScale(), 1.0f);
                    if (fCoerceAtLeast != this.LIZIZ) {
                        C969530bEC c969530bECLIZIZ = HomePageUIConfigExp.LIZIZ(fCoerceAtLeast);
                        if (c969530bECLIZIZ != null) {
                            this.LIZ = c969530bECLIZIZ;
                        }
                        this.LIZIZ = fCoerceAtLeast;
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float M3() {
                    Float fLJII;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLJII = c1fkbLJIIL.LJII()) != null) {
                        return fLJII.floatValue();
                    }
                    return 3.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float O3() {
                    Float fLJIIL;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLJIIL = c1fkbLJIIL.LJIIL()) != null) {
                        return fLJIIL.floatValue();
                    }
                    return 18.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float U3() {
                    Float fLIZJ;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLIZJ = c1fkbLJIIL.LIZJ()) != null) {
                        return fLIZJ.floatValue();
                    }
                    return 14.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float V3() {
                    Float fLIZIZ;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLIZIZ = c1fkbLJIIL.LIZIZ()) != null) {
                        return fLIZIZ.floatValue();
                    }
                    return 0.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float X3() {
                    Float fLIZIZ;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLIZIZ = c1fkaLJIIIIZZ.LIZIZ()) != null) {
                        return fLIZIZ.floatValue();
                    }
                    return -1.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float Z3() {
                    Float fLJIIJJI;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLJIIJJI = c1fkaLJIIIIZZ.LJIIJJI()) != null) {
                        return fLJIIJJI.floatValue();
                    }
                    return 4.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float b4() {
                    Float fLJIJ;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLJIJ = c1fkaLJIIIIZZ.LJIJ()) != null) {
                        return fLJIJ.floatValue();
                    }
                    return 4.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final boolean c4() {
                    Boolean boolLIZ;
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (boolLIZ = c1fk9LIZIZ.LIZ()) != null) {
                        return boolLIZ.booleanValue();
                    }
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final boolean g4() {
                    Boolean boolLIZ;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (boolLIZ = c1fkaLJIIIIZZ.LIZ()) != null) {
                        return boolLIZ.booleanValue();
                    }
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float k4() {
                    Float fLJFF;
                    LJIILIIL();
                    C969540bED c969540bEDLIZJ = this.LIZ.LIZJ();
                    if (c969540bEDLIZJ != null && (fLJFF = c969540bEDLIZJ.LJFF()) != null) {
                        return fLJFF.floatValue();
                    }
                    return 6.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float m4() {
                    Float fLJIIIZ;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLJIIIZ = c1fkbLJIIL.LJIIIZ()) != null) {
                        return fLJIIIZ.floatValue();
                    }
                    return 2.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float n4() {
                    Float fLJ;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLJ = c1fkbLJIIL.LJ()) != null) {
                        return fLJ.floatValue();
                    }
                    return 2.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float s3() {
                    Float fLIZJ;
                    C969540bED c969540bEDLIZJ = this.LIZ.LIZJ();
                    if (c969540bEDLIZJ != null && (fLIZJ = c969540bEDLIZJ.LIZJ()) != null) {
                        return fLIZJ.floatValue();
                    }
                    return this.LIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float t3() {
                    Float fLJIJJLI;
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (fLJIJJLI = c1fk9LIZIZ.LJIJJLI()) != null) {
                        return fLJIJJLI.floatValue();
                    }
                    return 44.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float v4() {
                    Float fLJFF;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLJFF = c1fkbLJIIL.LJFF()) != null) {
                        return fLJFF.floatValue();
                    }
                    return 1.5f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float x3() {
                    Float fLIZIZ;
                    C969540bED c969540bEDLIZJ = this.LIZ.LIZJ();
                    if (c969540bEDLIZJ != null && (fLIZIZ = c969540bEDLIZJ.LIZIZ()) != null) {
                        return fLIZIZ.floatValue();
                    }
                    return this.LIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float x4() {
                    Float fLJIIJ;
                    C1FKB c1fkbLJIIL = LJIIL();
                    if (c1fkbLJIIL != null && (fLJIIJ = c1fkbLJIIL.LJIIJ()) != null) {
                        return fLJIIJ.floatValue();
                    }
                    return 8.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final Pair<Integer, Integer> a4() {
                    float fFloatValue;
                    Float fLJII;
                    Float fLJI;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    float fFloatValue2 = 0.0f;
                    if (c1fkaLJIIIIZZ != null && (fLJI = c1fkaLJIIIIZZ.LJI()) != null) {
                        fFloatValue = fLJI.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    int i = -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    float fLJI2 = LJI();
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 != null && (fLJII = c1fkaLJIIIIZZ2.LJII()) != null) {
                        fFloatValue2 = fLJII.floatValue();
                    }
                    return new Pair<>(Integer.valueOf(i), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLJI2 - fFloatValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final Pair<Integer, Integer> t4() {
                    float fFloatValue;
                    float fFloatValue2;
                    Float fLIZLLL;
                    Float fLIZJ;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLIZJ = c1fkaLJIIIIZZ.LIZJ()) != null) {
                        fFloatValue = fLIZJ.floatValue();
                    } else {
                        fFloatValue = 7.0f;
                    }
                    int i = -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    float fLJI = LJI();
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 != null && (fLIZLLL = c1fkaLJIIIIZZ2.LIZLLL()) != null) {
                        fFloatValue2 = fLIZLLL.floatValue();
                    } else {
                        fFloatValue2 = 0.0f;
                    }
                    return new Pair<>(Integer.valueOf(i), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLJI - fFloatValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }

                {
                    Intrinsics.checkNotNullParameter(c969530bEC, "config");
                    this.LIZ = c969530bEC;
                    this.LIZIZ = LargeFontModeService.LIZ().getCurrentFontScale();
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float A3(int i) {
                    C2309121FJz c2309121FJzLJFF;
                    Float fLIZIZ;
                    List<C2309121FJz> listLIZJ = LIZJ();
                    if (listLIZJ != null && (c2309121FJzLJFF = LJFF(i, listLIZJ)) != null && (fLIZIZ = c2309121FJzLJFF.LIZIZ()) != null) {
                        return fLIZIZ.floatValue();
                    }
                    return 12.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void C3(DuxBadgeView duxBadgeView) {
                    if (duxBadgeView != null) {
                        duxBadgeView.setDotSizePx(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LJII(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float C4(int i) {
                    C2309121FJz c2309121FJzLJFF;
                    Float fLIZLLL;
                    List<C2309121FJz> listLJ = LJ();
                    if (listLJ != null && (c2309121FJzLJFF = LJFF(i, listLJ)) != null && (fLIZLLL = c2309121FJzLJFF.LIZLLL()) != null) {
                        return fLIZLLL.floatValue();
                    }
                    if (i == 0) {
                        return 12.0f;
                    }
                    return 6.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float F4(int i) {
                    C2309121FJz c2309121FJzLJFF;
                    Float fLIZ;
                    List<C2309121FJz> listLJ = LJ();
                    if (listLJ != null && (c2309121FJzLJFF = LJFF(i, listLJ)) != null && (fLIZ = c2309121FJzLJFF.LIZ()) != null) {
                        return fLIZ.floatValue();
                    }
                    return 0.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float I4(int i) {
                    C2309121FJz c2309121FJzLJFF;
                    Float fLIZIZ;
                    List<C2309121FJz> listLJ = LJ();
                    if (listLJ != null && (c2309121FJzLJFF = LJFF(i, listLJ)) != null && (fLIZIZ = c2309121FJzLJFF.LIZIZ()) != null) {
                        return fLIZIZ.floatValue();
                    }
                    if (i == 0) {
                        return 8.0f;
                    }
                    return 6.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float J3(int i) {
                    C2309121FJz c2309121FJzLJFF;
                    Float fLIZ;
                    List<C2309121FJz> listLIZJ = LIZJ();
                    if (listLIZJ != null && (c2309121FJzLJFF = LJFF(i, listLIZJ)) != null && (fLIZ = c2309121FJzLJFF.LIZ()) != null) {
                        return fLIZ.floatValue();
                    }
                    return 0.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float K4(int i) {
                    C2309121FJz c2309121FJzLJFF;
                    Float fLIZJ;
                    List<C2309121FJz> listLIZJ = LIZJ();
                    if (listLIZJ != null && (c2309121FJzLJFF = LJFF(i, listLIZJ)) != null && (fLIZJ = c2309121FJzLJFF.LIZJ()) != null) {
                        return fLIZJ.floatValue();
                    }
                    return 6.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float L4(int i) {
                    C2309121FJz c2309121FJzLJFF;
                    Float fLIZJ;
                    List<C2309121FJz> listLJ = LJ();
                    if (listLJ != null && (c2309121FJzLJFF = LJFF(i, listLJ)) != null && (fLIZJ = c2309121FJzLJFF.LIZJ()) != null) {
                        return fLIZJ.floatValue();
                    }
                    return 0.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void T3(DuxBadgeView duxBadgeView) {
                    float fFloatValue;
                    Float fLJIIIZ;
                    if (duxBadgeView != null) {
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJIIIZ = c1fk9LIZIZ.LJIIIZ()) != null) {
                            fFloatValue = fLJIIIZ.floatValue();
                        } else {
                            fFloatValue = 8.0f;
                        }
                        duxBadgeView.setDotSize((int) fFloatValue);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void e4(DuxTextView duxTextView) {
                    float fFloatValue;
                    Float fLJJIIZ;
                    if (duxTextView != null) {
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJJIIZ = c1fk9LIZIZ.LJJIIZ()) != null) {
                            fFloatValue = fLJJIIZ.floatValue();
                        } else {
                            fFloatValue = 11.0f;
                        }
                        duxTextView.setTextSize(1, fFloatValue);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void v3(DuxTextView duxTextView) {
                    float fFloatValue;
                    Float fLJIILLIIL;
                    if (duxTextView != null) {
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJIILLIIL = c1fk9LIZIZ.LJIILLIIL()) != null) {
                            fFloatValue = fLJIILLIIL.floatValue();
                        } else {
                            fFloatValue = 17.0f;
                        }
                        duxTextView.setTextSize(1, fFloatValue);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float z4(int i) {
                    C2309121FJz c2309121FJzLJFF;
                    Float fLIZLLL;
                    List<C2309121FJz> listLIZJ = LIZJ();
                    if (listLIZJ != null && (c2309121FJzLJFF = LJFF(i, listLIZJ)) != null && (fLIZLLL = c2309121FJzLJFF.LIZLLL()) != null) {
                        return fLIZLLL.floatValue();
                    }
                    return 0.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float B3(boolean z) {
                    C2309111FJy c2309111FJyLJIILLIIL;
                    Float fLIZ;
                    C2309111FJy c2309111FJyLJIILJJIL;
                    Float fLIZ2;
                    if (z) {
                        C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ != null && (c2309111FJyLJIILJJIL = c1fkaLJIIIIZZ.LJIILJJIL()) != null && (fLIZ2 = c2309111FJyLJIILJJIL.LIZ()) != null) {
                            return fLIZ2.floatValue();
                        }
                        return 8.5f;
                    }
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 != null && (c2309111FJyLJIILLIIL = c1fkaLJIIIIZZ2.LJIILLIIL()) != null && (fLIZ = c2309111FJyLJIILLIIL.LIZ()) != null) {
                        return fLIZ.floatValue();
                    }
                    return 12.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void F3(DuxBadgeView duxBadgeView) {
                    float fFloatValue;
                    float fFloatValue2;
                    Float fLJIJI;
                    Float fLJJ;
                    if (duxBadgeView != null) {
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJJ = c1fk9LIZIZ.LJJ()) != null) {
                            fFloatValue = fLJJ.floatValue();
                        } else {
                            fFloatValue = 18.0f;
                        }
                        int i = (int) fFloatValue;
                        C1FK9 c1fk9LIZIZ2 = LIZIZ();
                        if (c1fk9LIZIZ2 != null && (fLJIJI = c1fk9LIZIZ2.LJIJI()) != null) {
                            fFloatValue2 = fLJIJI.floatValue();
                        } else {
                            fFloatValue2 = 10.0f;
                        }
                        duxBadgeView.LJJ(fFloatValue2, i);
                        TextPaint paint = duxBadgeView.getPaint();
                        if (paint != null) {
                            paint.setFakeBoldText(false);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void H4(RemoteImageView remoteImageView) {
                    ViewGroup.LayoutParams layoutParams;
                    float fFloatValue;
                    Float fLJ;
                    if (remoteImageView != null && (layoutParams = remoteImageView.getLayoutParams()) != null) {
                        int i = LIZJ;
                        remoteImageView.setPadding(i, i, i, i);
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJ = c1fk9LIZIZ.LJ()) != null) {
                            fFloatValue = fLJ.floatValue();
                        } else {
                            fFloatValue = 28.0f;
                        }
                        int iRoundToInt = (i * 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.width = iRoundToInt;
                        layoutParams.height = iRoundToInt;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void L3(DuxTextView duxTextView) {
                    ViewGroup.LayoutParams layoutParams;
                    float fFloatValue;
                    Float fLJJIIJ;
                    ViewGroup.MarginLayoutParams marginLayoutParams = null;
                    if (duxTextView != null) {
                        layoutParams = duxTextView.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJJIIJ = c1fk9LIZIZ.LJJIIJ()) != null) {
                            fFloatValue = fLJJIIJ.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    if (duxTextView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams);
                    }
                }

                public final float LJIIIZ(boolean z) {
                    C2309111FJy c2309111FJyLJIILL;
                    Float fLIZ;
                    C2309111FJy c2309111FJyLJIILIIL;
                    Float fLIZ2;
                    if (z) {
                        C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ != null && (c2309111FJyLJIILIIL = c1fkaLJIIIIZZ.LJIILIIL()) != null && (fLIZ2 = c2309111FJyLJIILIIL.LIZ()) != null) {
                            return fLIZ2.floatValue();
                        }
                        return 8.5f;
                    }
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 != null && (c2309111FJyLJIILL = c1fkaLJIIIIZZ2.LJIILL()) != null && (fLIZ = c2309111FJyLJIILL.LIZ()) != null) {
                        return fLIZ.floatValue();
                    }
                    return 12.0f;
                }

                public final float LJIIJ(boolean z) {
                    C2309111FJy c2309111FJyLJIILL;
                    Float fLIZIZ;
                    C2309111FJy c2309111FJyLJIILIIL;
                    Float fLIZIZ2;
                    if (z) {
                        C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ != null && (c2309111FJyLJIILIIL = c1fkaLJIIIIZZ.LJIILIIL()) != null && (fLIZIZ2 = c2309111FJyLJIILIIL.LIZIZ()) != null) {
                            return fLIZIZ2.floatValue();
                        }
                        return -35.0f;
                    }
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 != null && (c2309111FJyLJIILL = c1fkaLJIIIIZZ2.LJIILL()) != null && (fLIZIZ = c2309111FJyLJIILL.LIZIZ()) != null) {
                        return fLIZIZ.floatValue();
                    }
                    return -32.0f;
                }

                public final float LJIIJJI(boolean z) {
                    C2309111FJy c2309111FJyLJIILL;
                    Float fLIZJ;
                    C2309111FJy c2309111FJyLJIILIIL;
                    Float fLIZJ2;
                    if (z) {
                        C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ == null || (c2309111FJyLJIILIIL = c1fkaLJIIIIZZ.LJIILIIL()) == null || (fLIZJ2 = c2309111FJyLJIILIIL.LIZJ()) == null) {
                            return -10.0f;
                        }
                        return fLIZJ2.floatValue();
                    }
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 == null || (c2309111FJyLJIILL = c1fkaLJIIIIZZ2.LJIILL()) == null || (fLIZJ = c2309111FJyLJIILL.LIZJ()) == null) {
                        return -10.0f;
                    }
                    return fLIZJ.floatValue();
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void N3(DuxImageView duxImageView) {
                    ViewGroup.LayoutParams layoutParams;
                    float fFloatValue;
                    Float fLJIIIZ;
                    if (duxImageView != null && (layoutParams = duxImageView.getLayoutParams()) != null) {
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJIIIZ = c1fk9LIZIZ.LJIIIZ()) != null) {
                            fFloatValue = fLJIIIZ.floatValue();
                        } else {
                            fFloatValue = 8.0f;
                        }
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.width = iRoundToInt;
                        layoutParams.height = iRoundToInt;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float R3(boolean z) {
                    C2309111FJy c2309111FJyLJIILLIIL;
                    Float fLIZJ;
                    C2309111FJy c2309111FJyLJIILJJIL;
                    Float fLIZJ2;
                    if (z) {
                        C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ == null || (c2309111FJyLJIILJJIL = c1fkaLJIIIIZZ.LJIILJJIL()) == null || (fLIZJ2 = c2309111FJyLJIILJJIL.LIZJ()) == null) {
                            return -10.0f;
                        }
                        return fLIZJ2.floatValue();
                    }
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 == null || (c2309111FJyLJIILLIIL = c1fkaLJIIIIZZ2.LJIILLIIL()) == null || (fLIZJ = c2309111FJyLJIILLIIL.LIZJ()) == null) {
                        return -10.0f;
                    }
                    return fLIZJ.floatValue();
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void f4(DuxTextView duxTextView) {
                    int iIntValue;
                    Integer numLJJII;
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (numLJJII = c1fk9LIZIZ.LJJII()) != null) {
                        iIntValue = numLJJII.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (iIntValue != 0) {
                        if (iIntValue == 1 && duxTextView != null) {
                            duxTextView.setTypeface(null, 1);
                            return;
                        }
                        return;
                    }
                    if (duxTextView == null) {
                        return;
                    }
                    duxTextView.setTypeface(null, 0);
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void l4(DuxBadgeView duxBadgeView) {
                    float fFloatValue;
                    Float fLJIILIIL;
                    if (duxBadgeView != null) {
                        int iLIZ = (int) LIZ();
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJIILIIL = c1fk9LIZIZ.LJIILIIL()) != null) {
                            fFloatValue = fLJIILIIL.floatValue();
                        } else {
                            fFloatValue = 12.0f;
                        }
                        duxBadgeView.LJJ(fFloatValue, iLIZ);
                        TextPaint paint = duxBadgeView.getPaint();
                        if (paint != null) {
                            paint.setFakeBoldText(true);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void u4(DuxTextView duxTextView) {
                    float fFloatValue;
                    Float fLJJIFFI;
                    if (HpBottomTabIconTextStyleExp.LIZ() && A4() == 1 && duxTextView != null) {
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJJIFFI = c1fk9LIZIZ.LJJIFFI()) != null) {
                            fFloatValue = fLJJIFFI.floatValue();
                        } else {
                            fFloatValue = 10.0f;
                        }
                        duxTextView.setTextSize(1, fFloatValue);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final float z3(boolean z) {
                    C2309111FJy c2309111FJyLJIILLIIL;
                    Float fLIZIZ;
                    C2309111FJy c2309111FJyLJIILJJIL;
                    Float fLIZIZ2;
                    if (z) {
                        C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ != null && (c2309111FJyLJIILJJIL = c1fkaLJIIIIZZ.LJIILJJIL()) != null && (fLIZIZ2 = c2309111FJyLJIILJJIL.LIZIZ()) != null) {
                            return fLIZIZ2.floatValue();
                        }
                        return -35.0f;
                    }
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 != null && (c2309111FJyLJIILLIIL = c1fkaLJIIIIZZ2.LJIILLIIL()) != null && (fLIZIZ = c2309111FJyLJIILLIIL.LIZIZ()) != null) {
                        return fLIZIZ.floatValue();
                    }
                    return -32.0f;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final Pair<Integer, Integer> E4(DuxBadgeView badgeView) {
                    float fFloatValue;
                    Float fLJIIIZ;
                    Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                    float fApplyDimension = TypedValue.applyDimension(1, R3(false), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    float measuredWidth = badgeView.getMeasuredWidth() - (TypedValue.applyDimension(1, B3(false), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) - fApplyDimension);
                    if (measuredWidth > 0.0f) {
                        fApplyDimension = Math.max(fApplyDimension - measuredWidth, TypedValue.applyDimension(1, z3(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    float fLJI = LJI();
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLJIIIZ = c1fkaLJIIIIZZ.LJIIIZ()) != null) {
                        fFloatValue = fLJIIIZ.floatValue();
                    } else {
                        fFloatValue = 6.0f;
                    }
                    return new Pair<>(Integer.valueOf((int) fApplyDimension), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLJI - fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }

                public final float LIZLLL(Float f) {
                    float fFloatValue;
                    Float fLJFF;
                    float fFloatValue2;
                    C1FK9 c1fk9LIZIZ;
                    Map<Integer, Float> mapLJI;
                    Float f2;
                    if (BottomTabHeightOptimizeExp.LIZIZ() && (c1fk9LIZIZ = LIZIZ()) != null && (mapLJI = c1fk9LIZIZ.LJI()) != null && (f2 = mapLJI.get(Integer.valueOf(BottomTabHeightOptimizeExp.LIZ()))) != null) {
                        fFloatValue = f2.floatValue();
                    } else {
                        C1FK9 c1fk9LIZIZ2 = LIZIZ();
                        if (c1fk9LIZIZ2 != null && (fLJFF = c1fk9LIZIZ2.LJFF()) != null) {
                            fFloatValue = fLJFF.floatValue();
                        } else {
                            fFloatValue = 18.0f;
                        }
                    }
                    if (f != null) {
                        fFloatValue2 = f.floatValue();
                    } else {
                        fFloatValue2 = 0.0f;
                    }
                    return RangesKt___RangesKt.coerceAtLeast(fFloatValue - fFloatValue2, 0.0f);
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void Q3(View view) {
                    RelativeLayout.LayoutParams layoutParams;
                    float fFloatValue;
                    Float fLJJIIJZLJL;
                    if (view == null) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.removeRule(13);
                        layoutParams.addRule(10, -1);
                        layoutParams.addRule(14, -1);
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJJIIJZLJL = c1fk9LIZIZ.LJJIIJZLJL()) != null) {
                            fFloatValue = fLJJIIJZLJL.floatValue();
                        } else {
                            fFloatValue = 8.0f;
                        }
                        layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void Y3(DuxImageView duxImageView) {
                    ViewGroup.LayoutParams layoutParams;
                    float fFloatValue;
                    Float fLJJIII;
                    if (HpBottomTabIconTextStyleExp.LIZ() && A4() == 1 && duxImageView != null && (layoutParams = duxImageView.getLayoutParams()) != null) {
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJJIII = c1fk9LIZIZ.LJJIII()) != null) {
                            fFloatValue = fLJJIII.floatValue();
                        } else {
                            fFloatValue = 28.0f;
                        }
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.width = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                        duxImageView.setAdjustViewBounds(true);
                        duxImageView.setScaleType(ImageView.ScaleType.FIT_START);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void i4(DuxImageView duxImageView) {
                    ViewGroup.LayoutParams layoutParams;
                    float fFloatValue;
                    Float fLJIIZILJ;
                    if (HpBottomTabIconTextStyleExp.LIZ() && A4() == 3 && duxImageView != null && (layoutParams = duxImageView.getLayoutParams()) != null) {
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJIIZILJ = c1fk9LIZIZ.LJIIZILJ()) != null) {
                            fFloatValue = fLJIIZILJ.floatValue();
                        } else {
                            fFloatValue = 32.0f;
                        }
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.width = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                        duxImageView.setAdjustViewBounds(true);
                        duxImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void j4(DuxTextView duxTextView) {
                    float fFloatValue;
                    Float fLJIILIIL;
                    if (duxTextView == null) {
                        return;
                    }
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (fLJIILIIL = c1fk9LIZIZ.LJIILIIL()) != null) {
                        fFloatValue = fLJIILIIL.floatValue();
                    } else {
                        fFloatValue = 12.0f;
                    }
                    duxTextView.setTextSize(1, fFloatValue);
                    duxTextView.getPaint().setFakeBoldText(true);
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    duxTextView.setMinWidth(iRoundToInt);
                    ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
                    layoutParams.height = iRoundToInt;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void o4(DuxBadgeView duxBadgeView) {
                    float fFloatValue;
                    float fFloatValue2;
                    Float fLJIIZILJ;
                    Float fLJIJI;
                    if (duxBadgeView != null) {
                        C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ != null && (fLJIJI = c1fkaLJIIIIZZ.LJIJI()) != null) {
                            fFloatValue = fLJIJI.floatValue();
                        } else {
                            fFloatValue = 16.0f;
                        }
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ2 != null && (fLJIIZILJ = c1fkaLJIIIIZZ2.LJIIZILJ()) != null) {
                            fFloatValue2 = fLJIIZILJ.floatValue();
                        } else {
                            fFloatValue2 = 10.0f;
                        }
                        duxBadgeView.LJJI(fFloatValue2, iRoundToInt);
                        TextPaint paint = duxBadgeView.getPaint();
                        if (paint != null) {
                            paint.setFakeBoldText(false);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final Pair<Integer, Integer> r4(int i) {
                    float fFloatValue;
                    Float fLIZLLL;
                    Float fLIZJ;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLIZJ = c1fkaLJIIIIZZ.LIZJ()) != null) {
                        fFloatValue = fLIZJ.floatValue();
                    } else {
                        fFloatValue = 7.0f;
                    }
                    float fFloatValue2 = 0.0f;
                    float fMin = Math.min((i / 2.0f) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (-fFloatValue) + LJII(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f);
                    float fLJI = LJI();
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 != null && (fLIZLLL = c1fkaLJIIIIZZ2.LIZLLL()) != null) {
                        fFloatValue2 = fLIZLLL.floatValue();
                    }
                    return new Pair<>(Integer.valueOf((int) fMin), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLJI - fFloatValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void s4(DuxBadgeView duxBadgeView) {
                    float fFloatValue;
                    float fFloatValue2;
                    Float fLJIIJ;
                    Float fLJIIL;
                    if (duxBadgeView != null) {
                        C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ != null && (fLJIIL = c1fkaLJIIIIZZ.LJIIL()) != null) {
                            fFloatValue = fLJIIL.floatValue();
                        } else {
                            fFloatValue = 16.0f;
                        }
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                        if (c1fkaLJIIIIZZ2 != null && (fLJIIJ = c1fkaLJIIIIZZ2.LJIIJ()) != null) {
                            fFloatValue2 = fLJIIJ.floatValue();
                        } else {
                            fFloatValue2 = 11.0f;
                        }
                        duxBadgeView.LJJI(fFloatValue2, iRoundToInt);
                        TextPaint paint = duxBadgeView.getPaint();
                        if (paint != null) {
                            paint.setFakeBoldText(true);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void u3(DuxTextView duxTextView) {
                    if (duxTextView != null) {
                        float fApplyDimension = TypedValue.applyDimension(1, LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension}, null, null));
                        DrawableCompat.wrap(shapeDrawable);
                        DrawableCompat.setTint(shapeDrawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getContext().getResources(), R.color.__res_0x7f060156));
                        duxTextView.setBackground(shapeDrawable);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final int w3(DuxBadgeView badgeView) {
                    float fFloatValue;
                    float fFloatValue2;
                    Float fLJIL;
                    Float fLJIIJ;
                    Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                    C1FK9 c1fk9LIZIZ = LIZIZ();
                    if (c1fk9LIZIZ != null && (fLJIIJ = c1fk9LIZIZ.LJIIJ()) != null) {
                        fFloatValue = fLJIIJ.floatValue();
                    } else {
                        fFloatValue = 6.0f;
                    }
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    C1FK9 c1fk9LIZIZ2 = LIZIZ();
                    if (c1fk9LIZIZ2 != null && (fLJIL = c1fk9LIZIZ2.LJIL()) != null) {
                        fFloatValue2 = fLJIL.floatValue();
                    } else {
                        fFloatValue2 = 24.0f;
                    }
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int i = iRoundToInt + iRoundToInt2;
                    int measuredWidth = badgeView.getMeasuredWidth() - i;
                    if (measuredWidth > 0 && i > 0) {
                        return Math.min(iRoundToInt + measuredWidth, RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, t3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - iRoundToInt2, 0));
                    }
                    return iRoundToInt;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void w4(DuxImageView duxImageView) {
                    float fFloatValue;
                    Float fLJJI;
                    Float fLJJI2;
                    if (duxImageView != null) {
                        ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        float fFloatValue2 = 24.0f;
                        if (c1fk9LIZIZ != null && (fLJJI2 = c1fk9LIZIZ.LJJI()) != null) {
                            fFloatValue = fLJJI2.floatValue();
                        } else {
                            fFloatValue = 24.0f;
                        }
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        C1FK9 c1fk9LIZIZ2 = LIZIZ();
                        if (c1fk9LIZIZ2 != null && (fLJJI = c1fk9LIZIZ2.LJJI()) != null) {
                            fFloatValue2 = fLJJI.floatValue();
                        }
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, duxImageView.getLayoutParams());
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final Pair<Integer, Integer> y3(int i) {
                    float fFloatValue;
                    Float fLJII;
                    Float fLJI;
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    float fFloatValue2 = 0.0f;
                    if (c1fkaLJIIIIZZ != null && (fLJI = c1fkaLJIIIIZZ.LJI()) != null) {
                        fFloatValue = fLJI.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    float fMin = Math.min(((i / 2.0f) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (-fFloatValue) + LJII(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - 1, 0.0f);
                    float fLJI2 = LJI();
                    C1FKA c1fkaLJIIIIZZ2 = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ2 != null && (fLJII = c1fkaLJIIIIZZ2.LJII()) != null) {
                        fFloatValue2 = fLJII.floatValue();
                    }
                    return new Pair<>(Integer.valueOf((int) fMin), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLJI2 - fFloatValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final Pair<Integer, Integer> p4(DuxBadgeView badgeView) {
                    float fFloatValue;
                    Float fLJ;
                    Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                    float fApplyDimension = TypedValue.applyDimension(1, LJIIJJI(false), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    float measuredWidth = badgeView.getMeasuredWidth() - (TypedValue.applyDimension(1, LJIIIZ(false), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) - fApplyDimension);
                    if (measuredWidth > 0.0f) {
                        fApplyDimension = Math.max(fApplyDimension - measuredWidth, TypedValue.applyDimension(1, LJIIJ(false), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - 1;
                    }
                    float fLJI = LJI();
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLJ = c1fkaLJIIIIZZ.LJ()) != null) {
                        fFloatValue = fLJ.floatValue();
                    } else {
                        fFloatValue = 6.0f;
                    }
                    return new Pair<>(Integer.valueOf((int) fApplyDimension), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLJI - fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void q4(RemoteImageView remoteImageView) {
                    RelativeLayout.LayoutParams layoutParams;
                    float fFloatValue;
                    float fFloatValue2;
                    Float fLJ;
                    Float fLJJIII;
                    Float fLJJIIJZLJL;
                    if (!HpBottomTabIconTextStyleExp.LIZ() || A4() != 1) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams2 = null;
                    if (remoteImageView != null) {
                        layoutParams2 = remoteImageView.getLayoutParams();
                    }
                    if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.removeRule(13);
                        layoutParams.addRule(10, -1);
                        layoutParams.addRule(14, -1);
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJJIIJZLJL = c1fk9LIZIZ.LJJIIJZLJL()) != null) {
                            fFloatValue = fLJJIIJZLJL.floatValue();
                        } else {
                            fFloatValue = 8.0f;
                        }
                        C1FK9 c1fk9LIZIZ2 = LIZIZ();
                        float fFloatValue3 = 28.0f;
                        if (c1fk9LIZIZ2 != null && (fLJJIII = c1fk9LIZIZ2.LJJIII()) != null) {
                            fFloatValue2 = fLJJIII.floatValue();
                        } else {
                            fFloatValue2 = 28.0f;
                        }
                        C1FK9 c1fk9LIZIZ3 = LIZIZ();
                        if (c1fk9LIZIZ3 != null && (fLJ = c1fk9LIZIZ3.LJ()) != null) {
                            fFloatValue3 = fLJ.floatValue();
                        }
                        float f = 2;
                        layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (fFloatValue + (fFloatValue2 / f)) - (fFloatValue3 / f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                    }
                }

                public static C2309121FJz LJFF(int i, List list) {
                    if (i >= 0 && i < list.size()) {
                        return (C2309121FJz) list.get(i);
                    }
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final boolean P3(DuxTextView tabCountDot, String str) {
                    Intrinsics.checkNotNullParameter(tabCountDot, "tabCountDot");
                    if (str != null && str.length() <= 1) {
                        ViewGroup.LayoutParams layoutParams = tabCountDot.getLayoutParams();
                        new TextPaint().setTextSize(tabCountDot.getTextSize());
                        layoutParams.width = tabCountDot.getMinWidth();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabCountDot, layoutParams);
                        return true;
                    }
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final Pair B4(int i, DuxBadgeView badgeView) {
                    float fFloatValue;
                    Float fLJIIIZ;
                    Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                    float fApplyDimension = TypedValue.applyDimension(1, R3(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    float measuredWidth = badgeView.getMeasuredWidth() - (TypedValue.applyDimension(1, B3(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) - fApplyDimension);
                    if (measuredWidth > 0.0f) {
                        fApplyDimension = Math.max(fApplyDimension - measuredWidth, TypedValue.applyDimension(1, z3(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - 1;
                    }
                    float fLJI = LJI();
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLJIIIZ = c1fkaLJIIIIZZ.LJIIIZ()) != null) {
                        fFloatValue = fLJIIIZ.floatValue();
                    } else {
                        fFloatValue = 6.0f;
                    }
                    return new Pair(Integer.valueOf((int) fApplyDimension), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLJI - fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final Pair S3(int i, DuxBadgeView badgeView) {
                    float fFloatValue;
                    Float fLJ;
                    Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                    float fApplyDimension = TypedValue.applyDimension(1, LJIIJJI(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    float measuredWidth = badgeView.getMeasuredWidth() - (TypedValue.applyDimension(1, LJIIIZ(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) - fApplyDimension);
                    if (measuredWidth > 0.0f) {
                        fApplyDimension = Math.max(fApplyDimension - measuredWidth, TypedValue.applyDimension(1, LJIIJ(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - 1;
                    }
                    float fLJI = LJI();
                    C1FKA c1fkaLJIIIIZZ = LJIIIIZZ();
                    if (c1fkaLJIIIIZZ != null && (fLJ = c1fkaLJIIIIZZ.LJ()) != null) {
                        fFloatValue = fLJ.floatValue();
                    } else {
                        fFloatValue = 6.0f;
                    }
                    return new Pair(Integer.valueOf((int) fApplyDimension), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLJI - fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }

                @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
                public final void h4(Context context, String str, View view, DuxImageView duxImageView, DuxBadgeView duxBadgeView, DuxBadgeView duxBadgeView2, DuxBadgeView duxBadgeView3, DuxTextView duxTextView, LottieAnimationView lottieAnimationView, HomeLottieView homeLottieView, Double d) {
                    ViewGroup.LayoutParams layoutParams;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewGroup.LayoutParams layoutParams2;
                    ViewGroup.MarginLayoutParams marginLayoutParams2;
                    ViewGroup.LayoutParams layoutParams3;
                    ViewGroup.MarginLayoutParams marginLayoutParams3;
                    ViewGroup.LayoutParams layoutParams4;
                    ViewGroup.MarginLayoutParams marginLayoutParams4;
                    ViewGroup.LayoutParams layoutParams5;
                    ViewGroup.MarginLayoutParams marginLayoutParams5;
                    ViewGroup.LayoutParams layoutParams6;
                    ViewGroup.MarginLayoutParams marginLayoutParams6;
                    ViewGroup.LayoutParams layoutParams7;
                    ViewGroup.MarginLayoutParams marginLayoutParams7;
                    float fFloatValue;
                    float fFloatValue2;
                    float fFloatValue3;
                    float fFloatValue4;
                    float fFloatValue5;
                    float fFloatValue6;
                    float fFloatValue7;
                    float fFloatValue8;
                    Float fLJIIJ;
                    Float fLJIIJJI;
                    Float fLIZJ;
                    Float fLIZLLL;
                    Float fLJII;
                    Float fLJIIIIZZ;
                    FontModeSyncServiceDefaultImpl.LJFF().isEnable();
                    if (context != null) {
                        if (view != null) {
                            layoutParams = view.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        } else {
                            marginLayoutParams = null;
                        }
                        if (duxImageView != null) {
                            layoutParams2 = duxImageView.getLayoutParams();
                        } else {
                            layoutParams2 = null;
                        }
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        } else {
                            marginLayoutParams2 = null;
                        }
                        if (duxBadgeView3 != null) {
                            layoutParams3 = duxBadgeView3.getLayoutParams();
                        } else {
                            layoutParams3 = null;
                        }
                        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        } else {
                            marginLayoutParams3 = null;
                        }
                        if (duxBadgeView != null) {
                            layoutParams4 = duxBadgeView.getLayoutParams();
                        } else {
                            layoutParams4 = null;
                        }
                        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        } else {
                            marginLayoutParams4 = null;
                        }
                        if (duxBadgeView2 != null) {
                            layoutParams5 = duxBadgeView2.getLayoutParams();
                        } else {
                            layoutParams5 = null;
                        }
                        if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
                        } else {
                            marginLayoutParams5 = null;
                        }
                        if (duxTextView != null) {
                            layoutParams6 = duxTextView.getLayoutParams();
                        } else {
                            layoutParams6 = null;
                        }
                        if (layoutParams6 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams6;
                        } else {
                            marginLayoutParams6 = null;
                        }
                        if (lottieAnimationView != null) {
                            layoutParams7 = lottieAnimationView.getLayoutParams();
                        } else {
                            layoutParams7 = null;
                        }
                        if (layoutParams7 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams7;
                        } else {
                            marginLayoutParams7 = null;
                        }
                        int rightPadding = 0;
                        if (homeLottieView != null && homeLottieView.getVisibility() == 0) {
                            rightPadding = homeLottieView.getRightPadding();
                        }
                        if (marginLayoutParams != null) {
                            int i = -rightPadding;
                            marginLayoutParams.leftMargin = i;
                            marginLayoutParams.setMarginStart(i);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                        }
                        C1FK9 c1fk9LIZIZ = LIZIZ();
                        if (c1fk9LIZIZ != null && (fLJIIIIZZ = c1fk9LIZIZ.LJIIIIZZ()) != null) {
                            fFloatValue = fLJIIIIZZ.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        int iDp2px = UnitUtils.dp2px(context, LIZLLL(Float.valueOf(fFloatValue)));
                        C1FK9 c1fk9LIZIZ2 = LIZIZ();
                        if (c1fk9LIZIZ2 != null && (fLJII = c1fk9LIZIZ2.LJII()) != null) {
                            fFloatValue2 = fLJII.floatValue();
                        } else {
                            fFloatValue2 = 0.0f;
                        }
                        Float fValueOf = Float.valueOf(fFloatValue2);
                        if (fValueOf != null) {
                            fFloatValue3 = fValueOf.floatValue();
                        } else {
                            fFloatValue3 = 0.0f;
                        }
                        int iDp2px2 = UnitUtils.dp2px(context, -fFloatValue3);
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.topMargin = iDp2px;
                            marginLayoutParams2.leftMargin = iDp2px2;
                            marginLayoutParams2.setMarginStart(iDp2px2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, marginLayoutParams2);
                        }
                        C1FK9 c1fk9LIZIZ3 = LIZIZ();
                        if (c1fk9LIZIZ3 != null && (fLIZLLL = c1fk9LIZIZ3.LIZLLL()) != null) {
                            fFloatValue4 = fLIZLLL.floatValue();
                        } else {
                            fFloatValue4 = 0.0f;
                        }
                        int iDp2px3 = UnitUtils.dp2px(context, LIZLLL(Float.valueOf(fFloatValue4)));
                        C1FK9 c1fk9LIZIZ4 = LIZIZ();
                        if (c1fk9LIZIZ4 != null && (fLIZJ = c1fk9LIZIZ4.LIZJ()) != null) {
                            fFloatValue5 = fLIZJ.floatValue();
                        } else {
                            fFloatValue5 = 0.0f;
                        }
                        Float fValueOf2 = Float.valueOf(fFloatValue5);
                        if (fValueOf2 != null) {
                            fFloatValue6 = fValueOf2.floatValue();
                        } else {
                            fFloatValue6 = 0.0f;
                        }
                        int iDp2px4 = UnitUtils.dp2px(context, -fFloatValue6) - LIZJ;
                        if (marginLayoutParams3 != null) {
                            marginLayoutParams3.topMargin = iDp2px3;
                            marginLayoutParams3.leftMargin = iDp2px4;
                            marginLayoutParams3.setMarginStart(iDp2px4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView3, marginLayoutParams3);
                        }
                        C1FK9 c1fk9LIZIZ5 = LIZIZ();
                        float fFloatValue9 = 6.0f;
                        if (c1fk9LIZIZ5 != null && (fLJIIJJI = c1fk9LIZIZ5.LJIIJJI()) != null) {
                            fFloatValue7 = fLJIIJJI.floatValue();
                        } else {
                            fFloatValue7 = 6.0f;
                        }
                        int iDp2px5 = UnitUtils.dp2px(context, LIZLLL(Float.valueOf(fFloatValue7)));
                        C1FK9 c1fk9LIZIZ6 = LIZIZ();
                        if (c1fk9LIZIZ6 != null && (fLJIIJ = c1fk9LIZIZ6.LJIIJ()) != null) {
                            fFloatValue9 = fLJIIJ.floatValue();
                        }
                        Float fValueOf3 = Float.valueOf(fFloatValue9);
                        if (fValueOf3 != null) {
                            fFloatValue8 = fValueOf3.floatValue();
                        } else {
                            fFloatValue8 = 0.0f;
                        }
                        int iDp2px6 = UnitUtils.dp2px(context, -fFloatValue8);
                        if (marginLayoutParams4 != null) {
                            marginLayoutParams4.topMargin = iDp2px5;
                            marginLayoutParams4.leftMargin = iDp2px6;
                            marginLayoutParams4.setMarginStart(iDp2px6);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView, marginLayoutParams4);
                        }
                        if (marginLayoutParams6 != null) {
                            marginLayoutParams6.topMargin = iDp2px5;
                            marginLayoutParams6.leftMargin = iDp2px6;
                            marginLayoutParams6.setMarginStart(iDp2px6);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams6);
                        }
                        if (marginLayoutParams5 != null) {
                            marginLayoutParams5.topMargin = iDp2px5;
                            marginLayoutParams5.leftMargin = iDp2px6;
                            marginLayoutParams5.setMarginStart(iDp2px6);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView2, marginLayoutParams5);
                        }
                        int iDp2px7 = UnitUtils.dp2px(context, 5.0d);
                        int i2 = -UnitUtils.dp2px(context, 6.0d);
                        if (marginLayoutParams7 != null) {
                            marginLayoutParams7.topMargin = iDp2px7;
                            marginLayoutParams7.leftMargin = i2;
                            marginLayoutParams7.setMarginStart(i2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, marginLayoutParams7);
                        }
                    }
                }
            };
        }
        return new IHomePageUIConfigProcessor() { // from class: X.1FJp
            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final int A4() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float D3() {
                return 9.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float E3() {
                return 1.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float G3() {
                return 24.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float I3() {
                return 26.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float K3() {
                return -1.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void L3(DuxTextView duxTextView) {
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void Q3(View view) {
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float U3() {
                return 14.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float V3() {
                return 2.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float X3() {
                return -1.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void Y3(DuxImageView duxImageView) {
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float Z3() {
                return 4.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float b4() {
                return 4.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final boolean c4() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void f4(DuxTextView duxTextView) {
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final boolean g4() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void i4(DuxImageView duxImageView) {
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float n4() {
                return 2.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void q4(RemoteImageView remoteImageView) {
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float s3() {
                return 1.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void u4(DuxTextView duxTextView) {
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float v4() {
                return 4.5f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float x3() {
                return 1.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float d4() {
                return 32.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final boolean y4() {
                return C1FK0.LJI();
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float H3() {
                float fFloatValue;
                Float fLJIIL = C1FK0.LJ().LJIIL();
                if (fLJIIL != null) {
                    fFloatValue = fLJIIL.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                return LIZ(4.0f, Float.valueOf(fFloatValue));
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float J4() {
                float fFloatValue;
                Float fLJIIIIZZ = C1FK0.LJ().LJIIIIZZ();
                if (fLJIIIIZZ != null) {
                    fFloatValue = fLJIIIIZZ.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                return LIZ(4.0f, Float.valueOf(fFloatValue));
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final boolean W3() {
                C2309061FJt c2309061FJtLJIILL = C2309041FJr.LIZJ().LJIILL();
                if (c2309061FJtLJIILL == null) {
                    return false;
                }
                return c2309061FJtLJIILL.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float t3() {
                return LIZ(44.0f, Float.valueOf(C2250301Cvh.LIZ.t3()));
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float D4() {
                C2309061FJt c2309061FJtLJIILL;
                C2309051FJs c2309051FJsLIZJ = C2309041FJr.LIZJ();
                int iIntValue = 0;
                if (Intrinsics.areEqual(c2309051FJsLIZJ.LIZ(), Boolean.TRUE) || ((c2309061FJtLJIILL = c2309051FJsLIZJ.LJIILL()) != null && c2309061FJtLJIILL.LIZ())) {
                    Integer numLJIIIIZZ = c2309051FJsLIZJ.LJIIIIZZ();
                    if (numLJIIIIZZ != null) {
                        iIntValue = numLJIIIIZZ.intValue();
                    }
                } else {
                    iIntValue = 17;
                }
                return iIntValue;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float G4() {
                int iLJ;
                C2309031FJq c2309031FJqLIZIZ;
                C2309061FJt c2309061FJtLJIILL = C2309041FJr.LIZJ().LJIILL();
                if (c2309061FJtLJIILL != null && c2309061FJtLJIILL.LIZ() && c2309061FJtLJIILL.LIZIZ() != null && (c2309031FJqLIZIZ = c2309061FJtLJIILL.LIZIZ()) != null) {
                    iLJ = c2309031FJqLIZIZ.LJ();
                } else {
                    iLJ = 6;
                }
                return iLJ;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float M3() {
                int iLIZJ;
                C2309031FJq c2309031FJqLIZIZ;
                C2309061FJt c2309061FJtLJIILL = C2309041FJr.LIZJ().LJIILL();
                if (c2309061FJtLJIILL != null && c2309061FJtLJIILL.LIZ() && c2309061FJtLJIILL.LIZIZ() != null && (c2309031FJqLIZIZ = c2309061FJtLJIILL.LIZIZ()) != null) {
                    iLIZJ = c2309031FJqLIZIZ.LIZJ();
                } else {
                    iLIZJ = 3;
                }
                return iLIZJ;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float O3() {
                int iLJI;
                C2309031FJq c2309031FJqLIZIZ;
                C2309061FJt c2309061FJtLJIILL = C2309041FJr.LIZJ().LJIILL();
                if (c2309061FJtLJIILL != null && c2309061FJtLJIILL.LIZ() && c2309061FJtLJIILL.LIZIZ() != null && (c2309031FJqLIZIZ = c2309061FJtLJIILL.LIZIZ()) != null) {
                    iLJI = c2309031FJqLIZIZ.LJI();
                } else {
                    iLJI = 20;
                }
                return iLJI / 2.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float k4() {
                C2309061FJt c2309061FJtLJIILL;
                C2309051FJs c2309051FJsLIZJ = C2309041FJr.LIZJ();
                int iIntValue = 0;
                if (Intrinsics.areEqual(c2309051FJsLIZJ.LIZ(), Boolean.TRUE) || ((c2309061FJtLJIILL = c2309051FJsLIZJ.LJIILL()) != null && c2309061FJtLJIILL.LIZ())) {
                    Integer numLJ = c2309051FJsLIZJ.LJ();
                    if (numLJ != null) {
                        iIntValue = numLJ.intValue();
                    }
                } else {
                    iIntValue = 13;
                }
                return iIntValue;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float m4() {
                int iLIZLLL;
                C2309031FJq c2309031FJqLIZIZ;
                C2309061FJt c2309061FJtLJIILL = C2309041FJr.LIZJ().LJIILL();
                if (c2309061FJtLJIILL != null && c2309061FJtLJIILL.LIZ() && c2309061FJtLJIILL.LIZIZ() != null && (c2309031FJqLIZIZ = c2309061FJtLJIILL.LIZIZ()) != null) {
                    iLIZLLL = c2309031FJqLIZIZ.LIZLLL();
                } else {
                    iLIZLLL = 2;
                }
                return iLIZLLL;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float x4() {
                int iLJFF;
                C2309031FJq c2309031FJqLIZIZ;
                C2309061FJt c2309061FJtLJIILL = C2309041FJr.LIZJ().LJIILL();
                if (c2309061FJtLJIILL != null && c2309061FJtLJIILL.LIZ() && c2309061FJtLJIILL.LIZIZ() != null && (c2309031FJqLIZIZ = c2309061FJtLJIILL.LIZIZ()) != null) {
                    iLJFF = c2309031FJqLIZIZ.LJFF();
                } else {
                    iLJFF = 8;
                }
                return iLJFF;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final Pair<Integer, Integer> a4() {
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (!C1FK0.LJFF()) {
                    float f = 0;
                    return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final Pair<Integer, Integer> t4() {
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (!C1FK0.LJFF()) {
                    float f = 0;
                    return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float A3(int i) {
                return C2309041FJr.LJII(i, true);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float C4(int i) {
                return C2309041FJr.LJIIJ(i, false);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float F4(int i) {
                return C2309041FJr.LJIIIZ(i, true);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float I4(int i) {
                return C2309041FJr.LJIIJ(i, true);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float J3(int i) {
                return C2309041FJr.LJI(i, true);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float K4(int i) {
                return C2309041FJr.LJI(i, false);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float L4(int i) {
                return C2309041FJr.LJIIIZ(i, false);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final Pair<Integer, Integer> r4(int i) {
                return t4();
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void u3(DuxTextView duxTextView) {
                C2250301Cvh.LIZ.u3(duxTextView);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void v3(DuxTextView duxTextView) {
                C2250301Cvh.LIZ.v3(duxTextView);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final Pair<Integer, Integer> y3(int i) {
                return a4();
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float z4(int i) {
                return C2309041FJr.LJII(i, false);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final int w3(DuxBadgeView badgeView) {
                Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                return C2250301Cvh.LIZ.w3(badgeView);
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float B3(boolean z) {
                Float fLIZ;
                C2309111FJy c2309111FJyLIZ = C2309041FJr.LIZ(z);
                if (c2309111FJyLIZ != null && (fLIZ = c2309111FJyLIZ.LIZ()) != null) {
                    return fLIZ.floatValue();
                }
                if (z) {
                    return 7.5f;
                }
                return 12.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float R3(boolean z) {
                Float fLIZJ;
                C2309111FJy c2309111FJyLIZ = C2309041FJr.LIZ(z);
                if (c2309111FJyLIZ != null && (fLIZJ = c2309111FJyLIZ.LIZJ()) != null) {
                    return fLIZJ.floatValue();
                }
                return -10.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void T3(DuxBadgeView duxBadgeView) {
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI() && C1FK0.LIZ() > 0.0f && duxBadgeView != null) {
                    duxBadgeView.setDotSize((int) C1FK0.LIZ());
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final float z3(boolean z) {
                Float fLIZIZ;
                C2309111FJy c2309111FJyLIZ = C2309041FJr.LIZ(z);
                if (c2309111FJyLIZ != null && (fLIZIZ = c2309111FJyLIZ.LIZIZ()) != null) {
                    return fLIZIZ.floatValue();
                }
                if (z) {
                    return -36.0f;
                }
                return -32.0f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void C3(DuxBadgeView duxBadgeView) {
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI()) {
                    Integer numLJIJI = C1FK0.LJ().LJIJI();
                    int iIntValue = 0;
                    if (numLJIJI != null && numLJIJI.intValue() > 0 && duxBadgeView != null) {
                        Integer numLJIJI2 = C1FK0.LJ().LJIJI();
                        if (numLJIJI2 != null) {
                            iIntValue = numLJIJI2.intValue();
                        }
                        duxBadgeView.setDotSize(iIntValue);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void H4(RemoteImageView remoteImageView) {
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI()) {
                    Float fLIZ = C1FK0.LJ().LIZ();
                    float fFloatValue = 0.0f;
                    if (fLIZ != null && fLIZ.floatValue() > 0.0f) {
                        Float fLIZ2 = C1FK0.LJ().LIZ();
                        if (fLIZ2 != null) {
                            fFloatValue = fLIZ2.floatValue();
                        }
                        if (remoteImageView != null) {
                            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                            double d = fFloatValue;
                            layoutParams.height = UnitUtils.dp2px(d);
                            layoutParams.width = UnitUtils.dp2px(d);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void N3(DuxImageView duxImageView) {
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI() && C1FK0.LIZ() > 0.0f) {
                    float fLIZ = C1FK0.LIZ();
                    if (duxImageView != null) {
                        ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
                        double d = fLIZ;
                        layoutParams.height = UnitUtils.dp2px(d);
                        layoutParams.width = UnitUtils.dp2px(d);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void e4(DuxTextView duxTextView) {
                float fFloatValue;
                if (duxTextView != null) {
                    Float fLJIILLIIL = C1FK0.LJ().LJIILLIIL();
                    if (fLJIILLIIL != null) {
                        fFloatValue = fLJIILLIIL.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    duxTextView.setTextSize(1, LIZ(11.0f, Float.valueOf(fFloatValue)));
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void l4(DuxBadgeView duxBadgeView) {
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI() && C1FK0.LIZIZ() > 0.0f && C1FK0.LIZJ() > 0.0f && duxBadgeView != null) {
                    duxBadgeView.LJJ(C1FK0.LIZIZ(), (int) C1FK0.LIZJ());
                    TextPaint paint = duxBadgeView.getPaint();
                    if (paint != null) {
                        paint.setFakeBoldText(true);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void w4(DuxImageView duxImageView) {
                if (duxImageView != null) {
                    ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, duxImageView.getLayoutParams());
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void F3(DuxBadgeView duxBadgeView) {
                Float fLJIILL;
                float fFloatValue;
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI()) {
                    Float fLJIIJJI = C1FK0.LJ().LJIIJJI();
                    float fFloatValue2 = 0.0f;
                    if (fLJIIJJI != null && fLJIIJJI.floatValue() > 0.0f && (fLJIILL = C1FK0.LJ().LJIILL()) != null && fLJIILL.floatValue() > 0.0f && duxBadgeView != null) {
                        Float fLJIILL2 = C1FK0.LJ().LJIILL();
                        if (fLJIILL2 != null) {
                            fFloatValue = fLJIILL2.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        int i = (int) fFloatValue;
                        Float fLJIIJJI2 = C1FK0.LJ().LJIIJJI();
                        if (fLJIIJJI2 != null) {
                            fFloatValue2 = fLJIIJJI2.floatValue();
                        }
                        duxBadgeView.LJJ(fFloatValue2, i);
                        TextPaint paint = duxBadgeView.getPaint();
                        if (paint != null) {
                            paint.setFakeBoldText(false);
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void j4(DuxTextView duxTextView) {
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI() && C1FK0.LIZIZ() > 0.0f && C1FK0.LIZJ() > 0.0f) {
                    float fLIZIZ = C1FK0.LIZIZ();
                    float fLIZJ = C1FK0.LIZJ();
                    if (duxTextView != null) {
                        duxTextView.setTextSize(1, fLIZIZ);
                        duxTextView.getPaint().setFakeBoldText(true);
                        double d = fLIZJ;
                        duxTextView.setMinWidth(UnitUtils.dp2px(d));
                        ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
                        layoutParams.height = UnitUtils.dp2px(d);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void o4(DuxBadgeView duxBadgeView) {
                Integer numLJIL;
                Integer numLJJ;
                int iIntValue;
                int iIntValue2;
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI() && (numLJIL = C1FK0.LJ().LJIL()) != null && numLJIL.intValue() > 0 && (numLJJ = C1FK0.LJ().LJJ()) != null && numLJJ.intValue() > 0 && duxBadgeView != null) {
                    Integer numLJJ2 = C1FK0.LJ().LJJ();
                    if (numLJJ2 != null) {
                        iIntValue = numLJJ2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer numLJIL2 = C1FK0.LJ().LJIL();
                    if (numLJIL2 != null) {
                        iIntValue2 = numLJIL2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    duxBadgeView.LJJ(iIntValue2, iIntValue);
                    TextPaint paint = duxBadgeView.getPaint();
                    if (paint != null) {
                        paint.setFakeBoldText(false);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void s4(DuxBadgeView duxBadgeView) {
                Integer numLJIJJLI;
                int iIntValue;
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI()) {
                    Integer numLJIJJ = C1FK0.LJ().LJIJJ();
                    int iIntValue2 = 0;
                    if (numLJIJJ != null && numLJIJJ.intValue() > 0 && (numLJIJJLI = C1FK0.LJ().LJIJJLI()) != null && numLJIJJLI.intValue() > 0 && duxBadgeView != null) {
                        Integer numLJIJJLI2 = C1FK0.LJ().LJIJJLI();
                        if (numLJIJJLI2 != null) {
                            iIntValue = numLJIJJLI2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer numLJIJJ2 = C1FK0.LJ().LJIJJ();
                        if (numLJIJJ2 != null) {
                            iIntValue2 = numLJIJJ2.intValue();
                        }
                        duxBadgeView.LJJ(iIntValue2, iIntValue);
                        TextPaint paint = duxBadgeView.getPaint();
                        if (paint != null) {
                            paint.setFakeBoldText(true);
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final Pair<Integer, Integer> E4(DuxBadgeView badgeView) {
                int iRoundToInt;
                Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                C1FJ4 c1fj4 = C1FJ4.LIZ;
                if (c1fj4.W3()) {
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.R3(false), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int measuredWidth = badgeView.getMeasuredWidth() - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.B3(false), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - iRoundToInt2);
                    if (measuredWidth > 0) {
                        iRoundToInt2 = Math.max(iRoundToInt2 - measuredWidth, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.z3(false), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    iRoundToInt = -iRoundToInt2;
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int measuredWidth2 = badgeView.getMeasuredWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (measuredWidth2 > 0) {
                        iRoundToInt = Math.min(iRoundToInt + measuredWidth2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
                if (!C1FK0.LJFF()) {
                    return new Pair<>(Integer.valueOf(iRoundToInt), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                return new Pair<>(Integer.valueOf(iRoundToInt), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final Pair<Integer, Integer> p4(DuxBadgeView badgeView) {
                Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int measuredWidth = badgeView.getMeasuredWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (measuredWidth > 0) {
                    iRoundToInt = Math.min(iRoundToInt + measuredWidth, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                if (!C1FK0.LJFF()) {
                    return new Pair<>(Integer.valueOf(iRoundToInt - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                return new Pair<>(Integer.valueOf(iRoundToInt - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }

            public static float LIZ(float f, Float f2) {
                if (f2 != null && f2.floatValue() > 0.0f) {
                    return f2.floatValue();
                }
                return f;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final boolean P3(DuxTextView tabCountDot, String str) {
                Intrinsics.checkNotNullParameter(tabCountDot, "tabCountDot");
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                if (C1FK0.LJI() && str != null && str.length() <= 1) {
                    ViewGroup.LayoutParams layoutParams = tabCountDot.getLayoutParams();
                    new TextPaint().setTextSize(tabCountDot.getTextSize());
                    layoutParams.width = tabCountDot.getMinWidth();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabCountDot, layoutParams);
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final Pair B4(int i, DuxBadgeView badgeView) {
                int measuredWidth;
                Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                C1FJ4 c1fj4 = C1FJ4.LIZ;
                if (c1fj4.W3()) {
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.R3(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int measuredWidth2 = badgeView.getMeasuredWidth() - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.B3(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - iRoundToInt);
                    if (measuredWidth2 > 0) {
                        iRoundToInt = Math.max(iRoundToInt - measuredWidth2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.z3(true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    measuredWidth = -iRoundToInt;
                } else {
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    measuredWidth = badgeView.getMeasuredWidth() - (i / 2);
                    if (measuredWidth <= iRoundToInt2) {
                        measuredWidth = iRoundToInt2;
                    }
                }
                if (!C1FK0.LJFF()) {
                    return new Pair(Integer.valueOf(measuredWidth), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                return new Pair(Integer.valueOf(measuredWidth), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final Pair S3(int i, DuxBadgeView badgeView) {
                Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                IDotSizeProcessor iDotSizeProcessor = C2250301Cvh.LIZ;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int measuredWidth = badgeView.getMeasuredWidth() - (i / 2);
                if (measuredWidth > iRoundToInt) {
                    iRoundToInt = measuredWidth;
                }
                if (!C1FK0.LJFF()) {
                    return new Pair(Integer.valueOf(iRoundToInt - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                return new Pair(Integer.valueOf(iRoundToInt - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }

            @Override // com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor
            public final void h4(Context context, String str, View view, DuxImageView duxImageView, DuxBadgeView duxBadgeView, DuxBadgeView duxBadgeView2, DuxBadgeView duxBadgeView3, DuxTextView duxTextView, LottieAnimationView lottieAnimationView, HomeLottieView homeLottieView, Double d) {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.LayoutParams layoutParams2;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                ViewGroup.LayoutParams layoutParams3;
                ViewGroup.MarginLayoutParams marginLayoutParams3;
                ViewGroup.LayoutParams layoutParams4;
                ViewGroup.MarginLayoutParams marginLayoutParams4;
                ViewGroup.LayoutParams layoutParams5;
                boolean z;
                int iDp2px;
                int iDp2px2;
                if (!C2250301Cvh.LIZ.LIZ(context, str, view, duxImageView, duxBadgeView, duxBadgeView2, duxBadgeView3, duxTextView, lottieAnimationView, homeLottieView)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = null;
                    if (view != null) {
                        layoutParams = view.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    if (duxImageView != null) {
                        layoutParams2 = duxImageView.getLayoutParams();
                    } else {
                        layoutParams2 = null;
                    }
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    } else {
                        marginLayoutParams2 = null;
                    }
                    if (duxBadgeView != null) {
                        layoutParams3 = duxBadgeView.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    } else {
                        marginLayoutParams3 = null;
                    }
                    if (duxBadgeView2 != null) {
                        layoutParams4 = duxBadgeView2.getLayoutParams();
                    } else {
                        layoutParams4 = null;
                    }
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    } else {
                        marginLayoutParams4 = null;
                    }
                    if (lottieAnimationView != null) {
                        layoutParams5 = lottieAnimationView.getLayoutParams();
                    } else {
                        layoutParams5 = null;
                    }
                    if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
                    }
                    if (homeLottieView != null && homeLottieView.getVisibility() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (homeLottieView != null) {
                            iDp2px = homeLottieView.getRightPadding();
                        } else {
                            iDp2px = UnitUtils.dp2px(8.0d);
                        }
                    } else {
                        iDp2px = 0;
                    }
                    int i = -iDp2px;
                    int iDp2px3 = UnitUtils.dp2px(8.0d);
                    if (d != null) {
                        iDp2px2 = UnitUtils.dp2px(d.doubleValue());
                    } else {
                        iDp2px2 = -UnitUtils.dp2px(4.0d);
                    }
                    int iDp2px4 = UnitUtils.dp2px(8.0d);
                    int i2 = -UnitUtils.dp2px(6.0d);
                    int iDp2px5 = UnitUtils.dp2px(16.0d);
                    int i3 = -UnitUtils.dp2px(4.0d);
                    int i4 = -UnitUtils.dp2px(6.0d);
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = 0;
                        marginLayoutParams.leftMargin = i;
                        marginLayoutParams.setMarginStart(i);
                    }
                    if (marginLayoutParams3 != null) {
                        marginLayoutParams3.topMargin = iDp2px3;
                        marginLayoutParams3.leftMargin = iDp2px2;
                        marginLayoutParams3.setMarginStart(iDp2px2);
                    }
                    if (marginLayoutParams4 != null) {
                        marginLayoutParams4.topMargin = iDp2px4;
                        marginLayoutParams4.leftMargin = i2;
                        marginLayoutParams4.setMarginStart(i2);
                    }
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.topMargin = iDp2px5;
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.leftMargin = 0;
                            marginLayoutParams2.setMarginStart(0);
                        }
                    }
                    if (marginLayoutParams5 != null) {
                        marginLayoutParams5.topMargin = i3;
                        marginLayoutParams5.leftMargin = i4;
                        marginLayoutParams5.setMarginStart(i4);
                    }
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    }
                    if (duxImageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, marginLayoutParams2);
                    }
                    if (duxBadgeView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView, marginLayoutParams3);
                    }
                    if (duxBadgeView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView2, marginLayoutParams4);
                    }
                    if (lottieAnimationView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, marginLayoutParams5);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jx_creative_publish_opt1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2201461Az7 c2201461Az7 = Target34AdaptionSettings.LIZ;
        C2201461Az7 c2201461Az72 = (C2201461Az7) settingsManager.getValueSafely("dsp_target_34_adaption", C2201461Az7.class, c2201461Az7);
        if (c2201461Az72 == null) {
            Target34AdaptionSettings.INSTANCE.getClass();
            return c2201461Az7;
        }
        return c2201461Az72;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C1ATY c1aty = (C1ATY) ABManager.getInstance().getValueSafely(true, "msg_two_floor_ue", 31744, C1ATY.class, MsgHeaderUEAb.LIZ);
        if (c1aty == null) {
            return new C1ATY();
        }
        return c1aty;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDspLargeFontHelper.class, false);
        if (serviceFromMap != null) {
            return (IDspLargeFontHelper) serviceFromMap;
        }
        return DspLargeFontHelper.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Quality[]{Quality.LOSSLESS, Quality.HIGHEST, Quality.HIGHER, Quality.MEDIUM});
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "xigua_diversion_filter_inner_flow", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"musicchanged", "playbacktimechanged", "play", "pause", "ended", "error", "loading", "loadlyrics", "loadlyricserror"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        AutoRefreshConfig autoRefreshConfig = C2AutoRefreshConfigExp.LIZ;
        AutoRefreshConfig autoRefreshConfig2 = (AutoRefreshConfig) aBManager.getValueSafely(true, "c2_outoftime_refresh", 31744, AutoRefreshConfig.class, autoRefreshConfig);
        if (autoRefreshConfig2 == null) {
            AutoRefreshConfig autoRefreshConfig3 = C2AutoRefreshConfigExp.LIZ;
            return autoRefreshConfig;
        }
        return autoRefreshConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        MimeType.Companion.getClass();
        return new C568730MCe(MediaType.IMAGE, C2376101Ht7.LIZ(true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        MimeType.Companion.getClass();
        return new C568730MCe(MediaType.IMAGE, C2376101Ht7.LIZ(false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_chunk_preload_cover_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_cover_preload_adaption", 31744, 0);
        Lazy lazy = C2CoverPreloadAdaptionExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        HangoutLongPressPanelConfig hangoutLongPressPanelConfig = HangoutLongPressPanelAB.LIZ;
        HangoutLongPressPanelConfig hangoutLongPressPanelConfig2 = (HangoutLongPressPanelConfig) aBManager.getValueSafely(true, "hangout_longpress_panel_config", 31744, HangoutLongPressPanelConfig.class, hangoutLongPressPanelConfig);
        if (hangoutLongPressPanelConfig2 != null) {
            return hangoutLongPressPanelConfig2;
        }
        return hangoutLongPressPanelConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_double_to_single_delay_exp", 31744, 0);
        Lazy lazy = C2DoubleToSingleDelayExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2EnablePullToRefresh c2EnablePullToRefresh = C2EnablePullToRefresh.LIZ;
        boolean z = true;
        if (C2EnablePullToRefresh.LJJ() != 1 && C2EnablePullToRefresh.LJJ() != 2 && C2EnablePullToRefresh.LJJ() != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        C2EnablePullToRefresh c2EnablePullToRefresh = C2EnablePullToRefresh.LIZ;
        if (C2EnablePullToRefresh.LJJ() != 2 && C2EnablePullToRefresh.LJJ() != 3) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        C2EnablePullToRefresh c2EnablePullToRefresh = C2EnablePullToRefresh.LIZ;
        if (C2EnablePullToRefresh.LJJ() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_db_refresh_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_feed_refresh_animation_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (((C2207401BKt) C2FeedSearchExp.LIZIZ.getValue()).LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (((C2207401BKt) C2FeedSearchExp.LIZIZ.getValue()).LIZIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        if (((HangoutLongPressPanelConfig) HangoutLongPressPanelAB.LIZIZ.getValue()).getVersion() >= 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return Integer.valueOf(((C2207401BKt) C2FeedSearchExp.LIZIZ.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2207401BKt c2207401BKt = C2FeedSearchExp.LIZ;
        C2207401BKt c2207401BKt2 = (C2207401BKt) aBManager.getValueSafely(true, "c2_feed_search", 31744, C2207401BKt.class, c2207401BKt);
        if (c2207401BKt2 == null) {
            C2207401BKt c2207401BKt3 = C2FeedSearchExp.LIZ;
            return c2207401BKt;
        }
        return c2207401BKt2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Boolean.valueOf(C2PreloadConfigExp.LJJ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Integer.valueOf(C2PreloadConfigExp.LJJ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Boolean.valueOf(C2PreloadConfigExp.LJJ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        boolean z = true;
        if (C2PreloadConfigExp.LJJ().LIZLLL() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Boolean.valueOf(C2PreloadConfigExp.LJJ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Integer.valueOf(C2PreloadConfigExp.LJJ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        String strLJI = C2PreloadConfigExp.LJJ().LJI();
        if (strLJI == null) {
            return "";
        }
        return strLJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Float.valueOf(C2PreloadConfigExp.LJJ().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        IEnterTabPredict.SCENE[] sceneArr = HangoutTabPreloadExperiment.LIZ;
        IEnterTabPredict.SCENE[] sceneArr2 = (IEnterTabPredict.SCENE[]) aBManager.getValueSafely(true, "hangout_tab_first_request_preload", 31744, IEnterTabPredict.SCENE[].class, sceneArr);
        if (sceneArr2 != null) {
            return sceneArr2;
        }
        return sceneArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Long.valueOf(C2PreloadConfigExp.LJJ().LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Integer.valueOf(C2PreloadConfigExp.LJJ().LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        boolean z = true;
        if (C2PreloadConfigExp.LJJ().LJIIJ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Integer.valueOf(C2PreloadConfigExp.LJJ().LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Boolean.valueOf(C2PreloadConfigExp.LJJ().LJIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1B7L c1b7l = C2PreloadConfigExp.LIZLLL;
        C1B7L c1b7l2 = (C1B7L) aBManager.getValueSafely(true, "c2_preload_config", 31744, C1B7L.class, c1b7l);
        if (c1b7l2 == null) {
            C2PreloadConfigExp.LIZJ.getClass();
            return c1b7l;
        }
        return c1b7l2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Integer.valueOf(C2PreloadConfigExp.LJJ().LJIILIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2PreloadConfigExp.LIZJ.getClass();
        return Long.valueOf(C2PreloadConfigExp.LJJ().LJIILJJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BI2 c1bi2 = C2RecFloatPlayerExp.LIZ;
        C1BI2 c1bi22 = (C1BI2) aBManager.getValueSafely(true, "c2_rec_float_window_exp", 31744, C1BI2.class, c1bi2);
        if (c1bi22 != null) {
            return c1bi22;
        }
        return c1bi2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2205031BBq c2205031BBq = C2RecommendExp.LIZ;
        C2205031BBq c2205031BBq2 = (C2205031BBq) aBManager.getValueSafely(true, "double_column_recommend_exp", 31744, C2205031BBq.class, c2205031BBq);
        if (c2205031BBq2 != null) {
            return c2205031BBq2;
        }
        return c2205031BBq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "c2_switch_directly_monitor_settings", 31744, 0);
        Lazy lazy = C2SwitchDirectlyMonitorSettings.LIZ;
        if (intValue != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C2206301BGn c2206301BGn = C2TopHeaderRefactor.LIZ;
        C2206301BGn c2206301BGn2 = (C2206301BGn) aBManager.getValueSafely(true, "dc_feed_search_bar_config", 31744, C2206301BGn.class, c2206301BGn);
        if (c2206301BGn2 != null) {
            return c2206301BGn2;
        }
        return c2206301BGn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = PreviewAutoRefreshExp.LIZ;
        return (PreviewRefreshConfig) aBManager.getValueSafely(true, "preview_refresh_dc", 31744, PreviewRefreshConfig.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C2207401BKt c2207401BKt = C2FeedSearchExp.LIZ;
        return new C1225960htn(((Number) C2FeedSearchExp.LJ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("smoothScroll", false);
            bundle.putString("enterType", ExitMethod.CLICK_BUTTON.getMethod());
            bundle.putString("parentTabId", "homepage_hot_container");
            topTabAbility.switchToTab("homepage_hot", bundle);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new ConnectMonitorInterceptor()).addInterceptor(new LunaHeaderInterceptor());
        Lazy lazy = JSONUtil.LIZ;
        return (RelatedApi) iBuilderAddInterceptor.addConverterFactory(GsonConverterFactory.create(JSONUtil.LIZIZ())).build().create(RelatedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        SearchPhotosDetailConfig.Config config = SearchPhotosDetailConfig.LIZ;
        Map<String, SearchPhotosDetailConfig.Icon> miniPageTopIcon = ((SearchPhotosDetailConfig.Config) SearchPhotosDetailConfig.LIZIZ.getValue()).getMiniPageTopIcon();
        if (miniPageTopIcon == null) {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("homepage_hangout", new SearchPhotosDetailConfig.Icon(true, false)));
        }
        return miniPageTopIcon;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        if (JXNewUserFirstLaunchOptAB.LIZ()) {
            return 900001;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("location_state_opt_repo", 1);
        LocationStateOptAB.LIZ.getClass();
        return Integer.valueOf(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("config", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = false;
        if (((C1BHU) C2RecSyncFrameStateOptExp.LIZIZ.getValue()).LIZ() && ((Number) C2FirstFrameSupportExp.LIZ.getValue()).intValue() >= 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(TransferApi.Companion.LIZIZ);
        if (ImNetMonitorReportSettings.LIZ()) {
            iBuilderCreateBuilder.addInterceptor(new ImNetMonitorInterceptor());
        }
        return (TransferApi) iBuilderCreateBuilder.build().create(TransferApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(C1ACW.LIZ()).addInterceptor(new ConnectMonitorInterceptor()).addInterceptor(new LunaHeaderInterceptor());
        Lazy lazy = JSONUtil.LIZ;
        return (ILunaPayApi) iBuilderAddInterceptor.addConverterFactory(GsonConverterFactory.create(JSONUtil.LIZIZ())).build().create(ILunaPayApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return (CommerceInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(C1ACW.LIZ()).addInterceptor(new ConnectMonitorInterceptor()).addInterceptor(new LunaHeaderInterceptor()).build().create(CommerceInfoApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1B7Y c1b7y = MLChannelFeedFastLoadMoreOpt.LIZ;
            C1B7Y c1b7y2 = (C1B7Y) aBManager.getValueSafely(true, "ml_channel_feed_fast_loadmore_opt", 31744, C1B7Y.class, c1b7y);
            if (c1b7y2 == null) {
                C1B7Y c1b7y3 = MLChannelFeedFastLoadMoreOpt.LIZ;
                return c1b7y;
            }
            return c1b7y2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLChannelFeedFastLoadMoreOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1B7Y c1b7y4 = MLChannelFeedFastLoadMoreOpt.LIZ;
            return MLChannelFeedFastLoadMoreOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1B6R c1b6r = MLChannelFeedPerfOpt.LIZ;
            C1B6R c1b6r2 = (C1B6R) aBManager.getValueSafely(true, "ml_channel_feed_perf_opt", 31744, C1B6R.class, c1b6r);
            if (c1b6r2 == null) {
                C1B6R c1b6r3 = MLChannelFeedPerfOpt.LIZ;
                return c1b6r;
            }
            return c1b6r2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLChannelFeedPerfOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1B6R c1b6r4 = MLChannelFeedPerfOpt.LIZ;
            return MLChannelFeedPerfOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Object next;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy = MonsterSingleTon.com_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy, "getServices(...)");
        Iterator it = CollectionsKt___CollectionsKt.toList(setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((PageLayoutStrategy) next).getStyle() == PageLayoutSetting.LIZLLL().LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PageLayoutStrategy pageLayoutStrategy = (PageLayoutStrategy) next;
        if (pageLayoutStrategy == null) {
            return new ComplexCardStrategy();
        }
        return pageLayoutStrategy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        int intValue;
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !PageLayoutSetting.LIZ()) {
            intValue = ABManager.getInstance().getIntValue(true, "ml_video_banner_vaild_type", 31744, 3);
        } else {
            intValue = 0;
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(CacheType.Horizontal, new C2181581AJl()), TuplesKt.to(CacheType.Normal, new C2181581AJl()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            NovelNotificationConfig novelNotificationConfig = NovelNotificationSetting.LIZIZ;
            NovelNotificationConfig novelNotificationConfig2 = (NovelNotificationConfig) settingsManager.getValueSafely("novel_notification_settings", NovelNotificationConfig.class, novelNotificationConfig);
            if (novelNotificationConfig2 == null) {
                NovelNotificationSetting.LIZ.getClass();
                return novelNotificationConfig;
            }
            return novelNotificationConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.set.NovelNotificationSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            NovelNotificationSetting.LIZ.getClass();
            return NovelNotificationSetting.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        int iLIZ = PageLayoutSetting.LIZLLL().LIZ();
        if (iLIZ == 2) {
            return new C2204311B8w();
        }
        if (iLIZ != 1 && iLIZ != -1 && iLIZ != 0 && iLIZ != 4) {
            return new C1B91();
        }
        return new C2204301B8v();
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Object next;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy = MonsterSingleTon.com_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy, "getServices(...)");
        Iterator it = CollectionsKt___CollectionsKt.toList(setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((PageLayoutStrategy) next).getStyle() == PageLayoutSetting.LIZLLL().LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PageLayoutStrategy pageLayoutStrategy = (PageLayoutStrategy) next;
        if (pageLayoutStrategy == null) {
            return new ComplexCardStrategy();
        }
        return pageLayoutStrategy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        Object next;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy = MonsterSingleTon.com_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy, "getServices(...)");
        Iterator it = CollectionsKt___CollectionsKt.toList(setCom_ss_android_ugc_aweme_ml_video_channel_repository_strategy_PageLayoutStrategy).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((PageLayoutStrategy) next).getStyle() == PageLayoutSetting.LIZLLL().LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PageLayoutStrategy pageLayoutStrategy = (PageLayoutStrategy) next;
        if (pageLayoutStrategy == null) {
            return new ComplexCardStrategy();
        }
        return pageLayoutStrategy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.se.mon.PageMonitor$isReplaceMode$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!CacheSetting.LIZ().LJI()) {
            if (MLChannelCacheCategoryOpt.LIZ().LJJ()) {
            }
            z = false;
            return Boolean.valueOf(z);
        }
        z = true;
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = PadJXOutFlowDrop3Experiment.LIZ;
        C1B7N c1b7n = (C1B7N) aBManager.getValueSafely(true, "pad_jx_outer_drop3", 31744, C1B7N.class, null);
        if (c1b7n == null) {
            if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                return new C1B7N(true, true, true);
            }
            return new C1B7N(false, false, false);
        }
        return c1b7n;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_tab_default_style", 31744, 0) == 1 || ABManager.getInstance().getIntValue(true, "playlet_tab_default_style", 31744, 0) == 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = false;
        if (!C2TopHeaderRefactor.LIZ() ? ABManager.getInstance().getIntValue(true, "c2_db_refresh_optimize", 31744, 0) != 0 : !C2FeedLoadingAnimationOptExp.LIZ()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        int iLJII;
        if (C2TopHeaderRefactor.LIZ()) {
            C2ViewHelper.LIZ.getClass();
            iLJII = C2ViewHelper.LJII(null);
        } else {
            C2ViewHelper.LIZ.getClass();
            iLJII = C2ViewHelper.LJII(null) + C2ViewHelper.LJFF();
        }
        return Integer.valueOf(iLJII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        List listAsList;
        List<List> listChunked;
        C1AA2 c1aa2 = (C1AA2) ABManager.getInstance().getValueSafely(true, "c2_rec_feed_motion_event_filter", 31744, C1AA2.class, C2RecFeedMotionEventFilterOpt.LIZIZ);
        if (c1aa2 == null) {
            c1aa2 = C2RecFeedMotionEventFilterOpt.LIZ;
        }
        Integer[] numArrLIZ = c1aa2.LIZ();
        if (numArrLIZ != null && (listAsList = ArraysKt___ArraysJvmKt.asList(numArrLIZ)) != null && (listChunked = CollectionsKt___CollectionsKt.chunked(listAsList, 2)) != null) {
            for (List list : listChunked) {
                if (list.size() >= 2) {
                    C2RecFeedMotionEventFilterOpt.LIZJ.put(list.get(0), list.get(1));
                }
            }
        }
        return c1aa2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        C1BUC c1buc = HpTabLoadingRefreshStyleExperiment.LIZ;
        C1BUC c1buc2 = (C1BUC) aBManager.getValueSafely(true, "hp_tab_refresh_style_config", 31744, C1BUC.class, c1buc);
        if (c1buc2 == null) {
            C1BUC c1buc3 = HpTabLoadingRefreshStyleExperiment.LIZ;
            return c1buc;
        }
        if (c1buc2.LIZIZ() && c1buc2.LIZJ() > 5000 && c1buc2.LIZJ() <= 60000 && c1buc2.LIZLLL() >= 0 && c1buc2.LIZLLL() <= 5000 && ArraysKt___ArraysKt.contains(new int[]{0, 1, 2, 3}, c1buc2.LJ())) {
            return c1buc2;
        }
        C1BUC c1buc4 = HpTabLoadingRefreshStyleExperiment.LIZ;
        return c1buc;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        C1B4J c1b4j;
        C1B4J[] c1b4jArr = new C1B4J[4];
        c1b4jArr[0] = new C1B4J() { // from class: X.1B4F
            public static void LIZJ(List list) {
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme = (Aweme) obj;
                    StringBuilder sb = StringBuilderCache.get();
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    sb.append(aid);
                    sb.append('0');
                    iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), aweme.getRequestId());
                    i = i2;
                }
            }

            @Override // X.C1B4J
            public final void LIZ(LoadMoreSource loadMoreSource, List<Aweme> awemes) {
                Intrinsics.checkNotNullParameter(loadMoreSource, "loadMoreSource");
                Intrinsics.checkNotNullParameter(awemes, "awemes");
                LIZJ(awemes);
            }

            @Override // X.C1B4J
            public final void LIZIZ(RefreshSource refreshSource, List<Aweme> awemes) {
                Intrinsics.checkNotNullParameter(refreshSource, "refreshSource");
                Intrinsics.checkNotNullParameter(awemes, "awemes");
                LIZJ(awemes);
            }
        };
        c1b4jArr[1] = new C1B4J() { // from class: X.1B4E
            @Override // X.C1B4J
            public final void LIZ(LoadMoreSource loadMoreSource, List<Aweme> awemes) {
                Intrinsics.checkNotNullParameter(loadMoreSource, "loadMoreSource");
                Intrinsics.checkNotNullParameter(awemes, "awemes");
            }

            @Override // X.C1B4J
            public final void LIZIZ(RefreshSource refreshSource, List<Aweme> awemes) {
                Intrinsics.checkNotNullParameter(refreshSource, "refreshSource");
                Intrinsics.checkNotNullParameter(awemes, "awemes");
                Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemes);
                if (aweme != null && !Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION)) {
                    int i = C1B4I.LIZ[refreshSource.ordinal()];
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            return;
                        }
                        OutFlowParamsManager outFlowParamsManager = OutFlowParamsManager.LIZ;
                        if (!OutFlowParamsManager.LIZIZ().LJII) {
                            return;
                        }
                        C1B47.LIZ(20, Integer.valueOf(aweme.getAwemeType()), aweme.getAid());
                        return;
                    }
                    C1B47.LIZ(19, Integer.valueOf(aweme.getAwemeType()), aweme.getAid());
                }
            }
        };
        int iLIZ = MLVideoBannerStrategy.LIZ();
        if (iLIZ != 0) {
            if (iLIZ != 1) {
                c1b4j = null;
            } else {
                c1b4j = new C1B4J() { // from class: X.1B4C
                    public boolean LIZ = true;

                    public static void LIZJ(List list, Function1 function1) {
                        String str;
                        String str2;
                        List<MediumVideoBannerStruct> listEmptyList;
                        ChanFeedVideoStruct chanFeedVideoStruct;
                        ChanFeedVideoStruct chanFeedVideoStruct2;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            Aweme aweme = (Aweme) obj;
                            if (aweme.getAwemeType() == 161 && ((Boolean) function1.invoke(aweme)).booleanValue()) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.size() < 2) {
                            return;
                        }
                        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) list, CollectionsKt___CollectionsKt.firstOrNull((List) arrayList));
                        if (iIndexOf >= 0) {
                            Aweme aweme2 = new Aweme();
                            aweme2.setAwemeType(161);
                            ChanFeedVideoStruct chanFeedVideoStruct3 = new ChanFeedVideoStruct();
                            Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                            String requestId = null;
                            if (aweme3 != null && (chanFeedVideoStruct2 = aweme3.chanFeedVideo) != null) {
                                str = chanFeedVideoStruct2.type;
                            } else {
                                str = null;
                            }
                            chanFeedVideoStruct3.type = str;
                            Aweme aweme4 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                            if (aweme4 != null && (chanFeedVideoStruct = aweme4.chanFeedVideo) != null) {
                                str2 = chanFeedVideoStruct.source;
                            } else {
                                str2 = null;
                            }
                            chanFeedVideoStruct3.source = str2;
                            aweme2.chanFeedVideo = chanFeedVideoStruct3;
                            GofeedBizStruct gofeedBizStruct = new GofeedBizStruct();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                GofeedBizStruct gofeedBizStruct2 = ((Aweme) it.next()).gofeedBizFields;
                                if (gofeedBizStruct2 == null || (listEmptyList = gofeedBizStruct2.mediumBannerList) == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listEmptyList);
                            }
                            gofeedBizStruct.mediumBannerList = arrayList2;
                            aweme2.gofeedBizFields = gofeedBizStruct;
                            Aweme aweme5 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                            if (aweme5 != null) {
                                requestId = aweme5.getRequestId();
                            }
                            aweme2.setRequestId(requestId);
                            AwemeUpdateManager.LIZ(aweme2);
                            list.removeAll(arrayList);
                            list.add(iIndexOf, aweme2);
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Aweme aweme6 = (Aweme) it2.next();
                            C1B48.LIZ(BannerDataError.MULTI_SAME_TYPE_BANNER, aweme6.getAid(), aweme6.getRequestId());
                        }
                    }

                    @Override // X.C1B4J
                    public final void LIZ(LoadMoreSource loadMoreSource, List<Aweme> awemes) {
                        boolean z;
                        Integer numValueOf;
                        Aweme aweme;
                        boolean z2;
                        Object next;
                        GofeedBizStruct gofeedBizStruct;
                        List<MediumVideoBannerStruct> list;
                        MediumVideoBannerStruct mediumVideoBannerStruct;
                        Intrinsics.checkNotNullParameter(loadMoreSource, "loadMoreSource");
                        Intrinsics.checkNotNullParameter(awemes, "awemes");
                        ArrayList arrayList = new ArrayList();
                        Iterator it = awemes.iterator();
                        while (true) {
                            z = true;
                            numValueOf = null;
                            String str = null;
                            numValueOf = null;
                            numValueOf = null;
                            numValueOf = null;
                            numValueOf = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next2 = it.next();
                            Aweme aweme2 = (Aweme) next2;
                            if (aweme2.getAwemeType() == 161) {
                                ChanFeedVideoStruct chanFeedVideoStruct = aweme2.chanFeedVideo;
                                if (chanFeedVideoStruct != null) {
                                    str = chanFeedVideoStruct.type;
                                }
                                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                    arrayList.add(next2);
                                }
                            }
                        }
                        awemes.removeAll(arrayList);
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Aweme aweme3 = (Aweme) it2.next();
                            C1B48.LIZ(BannerDataError.BIG_BANNER_NOT_FIRST_SCREEN, aweme3.getAid(), aweme3.getRequestId());
                        }
                        if (MLVBannerListExp.LIZJ() && MLVideoBannerStrategy.LIZ() == 0 && loadMoreSource == LoadMoreSource.NORMAL_REQ && this.LIZ) {
                            this.LIZ = false;
                            MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
                            List<? extends Aweme> list2 = BannerComponent.d;
                            if (list2 != null) {
                                Iterator<T> it3 = list2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next = it3.next();
                                        if (MLChannelFirstBannerUtils.LJIIL((Aweme) next)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                aweme = (Aweme) next;
                                if (aweme != null && (gofeedBizStruct = aweme.gofeedBizFields) != null && (list = gofeedBizStruct.mediumBannerList) != null && (mediumVideoBannerStruct = (MediumVideoBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                                    numValueOf = Integer.valueOf(mediumVideoBannerStruct.showStrategy);
                                }
                            } else {
                                aweme = null;
                            }
                            if (MLChannelFirstBannerUtils.LIZLLL() && aweme != null && !awemes.isEmpty() && numValueOf != null && numValueOf.intValue() == 3) {
                                if (MLChannelFirstBannerUtils.LJIIL(aweme)) {
                                    if (C1688430tvi.LIZJ((Aweme) CollectionsKt___CollectionsKt.getOrNull(awemes, 0))) {
                                        awemes.add(1, aweme);
                                        return;
                                    } else {
                                        awemes.add(0, aweme);
                                        return;
                                    }
                                }
                                return;
                            }
                            Logger logger = Logger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("processFirstBanner PACKER--return for:\ndisable show banner is ");
                            sb.append(!MLChannelFirstBannerUtils.LIZLLL());
                            sb.append("\nfirstBannerData-null is ");
                            if (aweme == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            sb.append(z2);
                            sb.append("\nsourceEmpty is ");
                            sb.append(awemes.isEmpty());
                            sb.append("\nshowStrategy = ");
                            if (numValueOf != null && numValueOf.intValue() == 3) {
                                z = false;
                            }
                            sb.append(z);
                            logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb));
                        }
                    }

                    @Override // X.C1B4J
                    public final void LIZIZ(RefreshSource refreshSource, List<Aweme> awemes) {
                        String str;
                        String str2;
                        String str3;
                        List<Aweme> listSortedWith;
                        Aweme awemePrevious;
                        String str4;
                        ArrayList arrayList;
                        BannerInsertSource insertSource;
                        String strJoinToString$default;
                        String aid;
                        String str5;
                        List<MediumVideoBannerStruct> list;
                        String str6;
                        String str7;
                        List<MediumVideoBannerStruct> list2;
                        MediumVideoBannerStruct mediumVideoBannerStruct;
                        Integer numValueOf;
                        Intrinsics.checkNotNullParameter(refreshSource, "refreshSource");
                        Intrinsics.checkNotNullParameter(awemes, "awemes");
                        int i = C1B4H.LIZ[refreshSource.ordinal()];
                        if (i != 1 && i != 2) {
                            return;
                        }
                        if (!MLVBannerListExp.LIZLLL() && refreshSource == RefreshSource.CACHE && (CacheSetting.LIZ().LJI() || MLChannelCacheCategoryOpt.LIZ().LJJ())) {
                            return;
                        }
                        List<? extends Aweme> list3 = BannerComponent.d;
                        if (list3 != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list3, new AComparatorS63S0000000_9(1))) != null) {
                            for (Aweme aweme : listSortedWith) {
                                GofeedBizStruct gofeedBizStruct = aweme.gofeedBizFields;
                                if (gofeedBizStruct == null || (list2 = gofeedBizStruct.mediumBannerList) == null || (mediumVideoBannerStruct = (MediumVideoBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (numValueOf = Integer.valueOf(mediumVideoBannerStruct.showStrategy)) == null || numValueOf.intValue() != 3) {
                                    ListIterator<Aweme> listIterator = awemes.listIterator(awemes.size());
                                    while (true) {
                                        if (listIterator.hasPrevious()) {
                                            awemePrevious = listIterator.previous();
                                            ChanFeedVideoStruct chanFeedVideoStruct = awemePrevious.chanFeedVideo;
                                            if (chanFeedVideoStruct != null) {
                                                str6 = chanFeedVideoStruct.type;
                                            } else {
                                                str6 = null;
                                            }
                                            ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
                                            if (chanFeedVideoStruct2 != null) {
                                                str7 = chanFeedVideoStruct2.type;
                                            } else {
                                                str7 = null;
                                            }
                                            if (Intrinsics.areEqual(str6, str7)) {
                                                break;
                                            }
                                        } else {
                                            awemePrevious = null;
                                            break;
                                        }
                                    }
                                    Aweme aweme2 = awemePrevious;
                                    if (C1689420txJ.LIZLLL(aweme)) {
                                        awemes.add(0, aweme);
                                    } else {
                                        awemes.add(C1689420txJ.LIZLLL((Aweme) CollectionsKt___CollectionsKt.getOrNull(awemes, 0)) ? 1 : 0, aweme);
                                    }
                                    if (aweme2 != null) {
                                        awemes.remove(aweme2);
                                        TypeIntrinsics.asMutableMap(RepeatFilter.LIZIZ).remove(aweme2.getAid());
                                    }
                                    ChanFeedVideoStruct chanFeedVideoStruct3 = aweme.chanFeedVideo;
                                    if (chanFeedVideoStruct3 != null) {
                                        str4 = chanFeedVideoStruct3.type;
                                    } else {
                                        str4 = null;
                                    }
                                    GofeedBizStruct gofeedBizStruct2 = aweme.gofeedBizFields;
                                    if (gofeedBizStruct2 != null && (list = gofeedBizStruct2.mediumBannerList) != null) {
                                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                        Iterator<T> it = list.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(((MediumVideoBannerStruct) it.next()).confId);
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    if (refreshSource == RefreshSource.CACHE) {
                                        insertSource = BannerInsertSource.CACHE;
                                    } else {
                                        insertSource = BannerInsertSource.REQUEST;
                                    }
                                    Intrinsics.checkNotNullParameter(insertSource, "insertSource");
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("type", str4);
                                    if (arrayList != null) {
                                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                                    } else {
                                        strJoinToString$default = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("insert_ids", strJoinToString$default);
                                    eventMapBuilderNewBuilder.appendParam("insert_source", insertSource.ordinal());
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_real_time_banner_insert", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "mlChannelRealTimeBannerInsertMob", "(Ljava/lang/String;Ljava/util/List;Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/BannerInsertSource;)V", ProfileManager.VERSION);
                                    if (aweme2 != null) {
                                        aid = aweme2.getAid();
                                        ChanFeedVideoStruct chanFeedVideoStruct4 = aweme2.chanFeedVideo;
                                        if (chanFeedVideoStruct4 != null) {
                                            str5 = chanFeedVideoStruct4.type;
                                        }
                                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder2.appendParam("aid", aid);
                                        eventMapBuilderNewBuilder2.appendParam("type", str5);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_real_time_banner_replace_data", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "mlChannelRealTimeBannerReplaceData", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                                    } else {
                                        aid = null;
                                    }
                                    str5 = null;
                                    EventMapBuilder eventMapBuilderNewBuilder22 = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder22.appendParam("aid", aid);
                                    eventMapBuilderNewBuilder22.appendParam("type", str5);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_real_time_banner_replace_data", eventMapBuilderNewBuilder22.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "mlChannelRealTimeBannerReplaceData", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                                }
                            }
                        }
                        Iterator it2 = awemes.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            Aweme aweme3 = (Aweme) next;
                            if (aweme3.getAwemeType() == 161) {
                                ChanFeedVideoStruct chanFeedVideoStruct5 = aweme3.chanFeedVideo;
                                if (chanFeedVideoStruct5 != null) {
                                    str2 = chanFeedVideoStruct5.type;
                                } else {
                                    str2 = null;
                                }
                                if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                                    if (next != null && !((Boolean) MLVideoBannerMultiEnable.LIZIZ.getValue()).booleanValue()) {
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj : awemes) {
                                            Aweme aweme4 = (Aweme) obj;
                                            if (aweme4.getAwemeType() == 161) {
                                                ChanFeedVideoStruct chanFeedVideoStruct6 = aweme4.chanFeedVideo;
                                                if (chanFeedVideoStruct6 != null) {
                                                    str3 = chanFeedVideoStruct6.type;
                                                } else {
                                                    str3 = null;
                                                }
                                                if (!Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
                                                    arrayList2.add(obj);
                                                }
                                            }
                                        }
                                        awemes.removeAll(arrayList2);
                                        Iterator it3 = arrayList2.iterator();
                                        while (it3.hasNext()) {
                                            Aweme aweme5 = (Aweme) it3.next();
                                            C1B48.LIZ(BannerDataError.UNSUPPORT_MULTI_BANNER, aweme5.getAid(), aweme5.getRequestId());
                                        }
                                    }
                                }
                            }
                        }
                        LIZJ(awemes, AFLambdaS362S0000000_9.get$arr$(BalanceExecutionNormalLow.ID));
                        LIZJ(awemes, AFLambdaS362S0000000_9.get$arr$(161));
                        int i2 = 0;
                        for (Aweme aweme6 : awemes) {
                            if (aweme6.getAwemeType() == 161) {
                                ChanFeedVideoStruct chanFeedVideoStruct7 = aweme6.chanFeedVideo;
                                if (chanFeedVideoStruct7 != null) {
                                    str = chanFeedVideoStruct7.type;
                                } else {
                                    str = null;
                                }
                                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                    if (i2 <= 0) {
                                        return;
                                    }
                                    Aweme aweme7 = awemes.get(i2);
                                    awemes.remove(aweme7);
                                    awemes.add(0, aweme7);
                                    C1B48.LIZ(BannerDataError.BIG_BANNER_NOT_FIRST, aweme7.getAid(), aweme7.getRequestId());
                                    return;
                                }
                            }
                            i2++;
                        }
                    }
                };
            }
        } else if (MLVBannerListExp.LIZJ()) {
            c1b4j = new C1B4J() { // from class: X.1B4C
                public boolean LIZ = true;

                public static void LIZJ(List list, Function1 function1) {
                    String str;
                    String str2;
                    List<MediumVideoBannerStruct> listEmptyList;
                    ChanFeedVideoStruct chanFeedVideoStruct;
                    ChanFeedVideoStruct chanFeedVideoStruct2;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        Aweme aweme = (Aweme) obj;
                        if (aweme.getAwemeType() == 161 && ((Boolean) function1.invoke(aweme)).booleanValue()) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.size() < 2) {
                        return;
                    }
                    int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) list, CollectionsKt___CollectionsKt.firstOrNull((List) arrayList));
                    if (iIndexOf >= 0) {
                        Aweme aweme2 = new Aweme();
                        aweme2.setAwemeType(161);
                        ChanFeedVideoStruct chanFeedVideoStruct3 = new ChanFeedVideoStruct();
                        Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                        String requestId = null;
                        if (aweme3 != null && (chanFeedVideoStruct2 = aweme3.chanFeedVideo) != null) {
                            str = chanFeedVideoStruct2.type;
                        } else {
                            str = null;
                        }
                        chanFeedVideoStruct3.type = str;
                        Aweme aweme4 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                        if (aweme4 != null && (chanFeedVideoStruct = aweme4.chanFeedVideo) != null) {
                            str2 = chanFeedVideoStruct.source;
                        } else {
                            str2 = null;
                        }
                        chanFeedVideoStruct3.source = str2;
                        aweme2.chanFeedVideo = chanFeedVideoStruct3;
                        GofeedBizStruct gofeedBizStruct = new GofeedBizStruct();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            GofeedBizStruct gofeedBizStruct2 = ((Aweme) it.next()).gofeedBizFields;
                            if (gofeedBizStruct2 == null || (listEmptyList = gofeedBizStruct2.mediumBannerList) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listEmptyList);
                        }
                        gofeedBizStruct.mediumBannerList = arrayList2;
                        aweme2.gofeedBizFields = gofeedBizStruct;
                        Aweme aweme5 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                        if (aweme5 != null) {
                            requestId = aweme5.getRequestId();
                        }
                        aweme2.setRequestId(requestId);
                        AwemeUpdateManager.LIZ(aweme2);
                        list.removeAll(arrayList);
                        list.add(iIndexOf, aweme2);
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Aweme aweme6 = (Aweme) it2.next();
                        C1B48.LIZ(BannerDataError.MULTI_SAME_TYPE_BANNER, aweme6.getAid(), aweme6.getRequestId());
                    }
                }

                @Override // X.C1B4J
                public final void LIZ(LoadMoreSource loadMoreSource, List<Aweme> awemes) {
                    boolean z;
                    Integer numValueOf;
                    Aweme aweme;
                    boolean z2;
                    Object next;
                    GofeedBizStruct gofeedBizStruct;
                    List<MediumVideoBannerStruct> list;
                    MediumVideoBannerStruct mediumVideoBannerStruct;
                    Intrinsics.checkNotNullParameter(loadMoreSource, "loadMoreSource");
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = awemes.iterator();
                    while (true) {
                        z = true;
                        numValueOf = null;
                        String str = null;
                        numValueOf = null;
                        numValueOf = null;
                        numValueOf = null;
                        numValueOf = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next2 = it.next();
                        Aweme aweme2 = (Aweme) next2;
                        if (aweme2.getAwemeType() == 161) {
                            ChanFeedVideoStruct chanFeedVideoStruct = aweme2.chanFeedVideo;
                            if (chanFeedVideoStruct != null) {
                                str = chanFeedVideoStruct.type;
                            }
                            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                arrayList.add(next2);
                            }
                        }
                    }
                    awemes.removeAll(arrayList);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Aweme aweme3 = (Aweme) it2.next();
                        C1B48.LIZ(BannerDataError.BIG_BANNER_NOT_FIRST_SCREEN, aweme3.getAid(), aweme3.getRequestId());
                    }
                    if (MLVBannerListExp.LIZJ() && MLVideoBannerStrategy.LIZ() == 0 && loadMoreSource == LoadMoreSource.NORMAL_REQ && this.LIZ) {
                        this.LIZ = false;
                        MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
                        List<? extends Aweme> list2 = BannerComponent.d;
                        if (list2 != null) {
                            Iterator<T> it3 = list2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (MLChannelFirstBannerUtils.LJIIL((Aweme) next)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            aweme = (Aweme) next;
                            if (aweme != null && (gofeedBizStruct = aweme.gofeedBizFields) != null && (list = gofeedBizStruct.mediumBannerList) != null && (mediumVideoBannerStruct = (MediumVideoBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                                numValueOf = Integer.valueOf(mediumVideoBannerStruct.showStrategy);
                            }
                        } else {
                            aweme = null;
                        }
                        if (MLChannelFirstBannerUtils.LIZLLL() && aweme != null && !awemes.isEmpty() && numValueOf != null && numValueOf.intValue() == 3) {
                            if (MLChannelFirstBannerUtils.LJIIL(aweme)) {
                                if (C1688430tvi.LIZJ((Aweme) CollectionsKt___CollectionsKt.getOrNull(awemes, 0))) {
                                    awemes.add(1, aweme);
                                    return;
                                } else {
                                    awemes.add(0, aweme);
                                    return;
                                }
                            }
                            return;
                        }
                        Logger logger = Logger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("processFirstBanner PACKER--return for:\ndisable show banner is ");
                        sb.append(!MLChannelFirstBannerUtils.LIZLLL());
                        sb.append("\nfirstBannerData-null is ");
                        if (aweme == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        sb.append(z2);
                        sb.append("\nsourceEmpty is ");
                        sb.append(awemes.isEmpty());
                        sb.append("\nshowStrategy = ");
                        if (numValueOf != null && numValueOf.intValue() == 3) {
                            z = false;
                        }
                        sb.append(z);
                        logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb));
                    }
                }

                @Override // X.C1B4J
                public final void LIZIZ(RefreshSource refreshSource, List<Aweme> awemes) {
                    String str;
                    String str2;
                    String str3;
                    List<Aweme> listSortedWith;
                    Aweme awemePrevious;
                    String str4;
                    ArrayList arrayList;
                    BannerInsertSource insertSource;
                    String strJoinToString$default;
                    String aid;
                    String str5;
                    List<MediumVideoBannerStruct> list;
                    String str6;
                    String str7;
                    List<MediumVideoBannerStruct> list2;
                    MediumVideoBannerStruct mediumVideoBannerStruct;
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(refreshSource, "refreshSource");
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    int i = C1B4H.LIZ[refreshSource.ordinal()];
                    if (i != 1 && i != 2) {
                        return;
                    }
                    if (!MLVBannerListExp.LIZLLL() && refreshSource == RefreshSource.CACHE && (CacheSetting.LIZ().LJI() || MLChannelCacheCategoryOpt.LIZ().LJJ())) {
                        return;
                    }
                    List<? extends Aweme> list3 = BannerComponent.d;
                    if (list3 != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list3, new AComparatorS63S0000000_9(1))) != null) {
                        for (Aweme aweme : listSortedWith) {
                            GofeedBizStruct gofeedBizStruct = aweme.gofeedBizFields;
                            if (gofeedBizStruct == null || (list2 = gofeedBizStruct.mediumBannerList) == null || (mediumVideoBannerStruct = (MediumVideoBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (numValueOf = Integer.valueOf(mediumVideoBannerStruct.showStrategy)) == null || numValueOf.intValue() != 3) {
                                ListIterator<Aweme> listIterator = awemes.listIterator(awemes.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        awemePrevious = listIterator.previous();
                                        ChanFeedVideoStruct chanFeedVideoStruct = awemePrevious.chanFeedVideo;
                                        if (chanFeedVideoStruct != null) {
                                            str6 = chanFeedVideoStruct.type;
                                        } else {
                                            str6 = null;
                                        }
                                        ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
                                        if (chanFeedVideoStruct2 != null) {
                                            str7 = chanFeedVideoStruct2.type;
                                        } else {
                                            str7 = null;
                                        }
                                        if (Intrinsics.areEqual(str6, str7)) {
                                            break;
                                        }
                                    } else {
                                        awemePrevious = null;
                                        break;
                                    }
                                }
                                Aweme aweme2 = awemePrevious;
                                if (C1689420txJ.LIZLLL(aweme)) {
                                    awemes.add(0, aweme);
                                } else {
                                    awemes.add(C1689420txJ.LIZLLL((Aweme) CollectionsKt___CollectionsKt.getOrNull(awemes, 0)) ? 1 : 0, aweme);
                                }
                                if (aweme2 != null) {
                                    awemes.remove(aweme2);
                                    TypeIntrinsics.asMutableMap(RepeatFilter.LIZIZ).remove(aweme2.getAid());
                                }
                                ChanFeedVideoStruct chanFeedVideoStruct3 = aweme.chanFeedVideo;
                                if (chanFeedVideoStruct3 != null) {
                                    str4 = chanFeedVideoStruct3.type;
                                } else {
                                    str4 = null;
                                }
                                GofeedBizStruct gofeedBizStruct2 = aweme.gofeedBizFields;
                                if (gofeedBizStruct2 != null && (list = gofeedBizStruct2.mediumBannerList) != null) {
                                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                    Iterator<T> it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((MediumVideoBannerStruct) it.next()).confId);
                                    }
                                } else {
                                    arrayList = null;
                                }
                                if (refreshSource == RefreshSource.CACHE) {
                                    insertSource = BannerInsertSource.CACHE;
                                } else {
                                    insertSource = BannerInsertSource.REQUEST;
                                }
                                Intrinsics.checkNotNullParameter(insertSource, "insertSource");
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("type", str4);
                                if (arrayList != null) {
                                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                                } else {
                                    strJoinToString$default = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("insert_ids", strJoinToString$default);
                                eventMapBuilderNewBuilder.appendParam("insert_source", insertSource.ordinal());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_real_time_banner_insert", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "mlChannelRealTimeBannerInsertMob", "(Ljava/lang/String;Ljava/util/List;Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/BannerInsertSource;)V", ProfileManager.VERSION);
                                if (aweme2 != null) {
                                    aid = aweme2.getAid();
                                    ChanFeedVideoStruct chanFeedVideoStruct4 = aweme2.chanFeedVideo;
                                    if (chanFeedVideoStruct4 != null) {
                                        str5 = chanFeedVideoStruct4.type;
                                    }
                                    EventMapBuilder eventMapBuilderNewBuilder22 = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder22.appendParam("aid", aid);
                                    eventMapBuilderNewBuilder22.appendParam("type", str5);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_real_time_banner_replace_data", eventMapBuilderNewBuilder22.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "mlChannelRealTimeBannerReplaceData", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                                } else {
                                    aid = null;
                                }
                                str5 = null;
                                EventMapBuilder eventMapBuilderNewBuilder222 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder222.appendParam("aid", aid);
                                eventMapBuilderNewBuilder222.appendParam("type", str5);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_real_time_banner_replace_data", eventMapBuilderNewBuilder222.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLVideoRealTimeBannerMobKt", "mlChannelRealTimeBannerReplaceData", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                            }
                        }
                    }
                    Iterator it2 = awemes.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        Aweme aweme3 = (Aweme) next;
                        if (aweme3.getAwemeType() == 161) {
                            ChanFeedVideoStruct chanFeedVideoStruct5 = aweme3.chanFeedVideo;
                            if (chanFeedVideoStruct5 != null) {
                                str2 = chanFeedVideoStruct5.type;
                            } else {
                                str2 = null;
                            }
                            if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                                if (next != null && !((Boolean) MLVideoBannerMultiEnable.LIZIZ.getValue()).booleanValue()) {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj : awemes) {
                                        Aweme aweme4 = (Aweme) obj;
                                        if (aweme4.getAwemeType() == 161) {
                                            ChanFeedVideoStruct chanFeedVideoStruct6 = aweme4.chanFeedVideo;
                                            if (chanFeedVideoStruct6 != null) {
                                                str3 = chanFeedVideoStruct6.type;
                                            } else {
                                                str3 = null;
                                            }
                                            if (!Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
                                                arrayList2.add(obj);
                                            }
                                        }
                                    }
                                    awemes.removeAll(arrayList2);
                                    Iterator it3 = arrayList2.iterator();
                                    while (it3.hasNext()) {
                                        Aweme aweme5 = (Aweme) it3.next();
                                        C1B48.LIZ(BannerDataError.UNSUPPORT_MULTI_BANNER, aweme5.getAid(), aweme5.getRequestId());
                                    }
                                }
                            }
                        }
                    }
                    LIZJ(awemes, AFLambdaS362S0000000_9.get$arr$(BalanceExecutionNormalLow.ID));
                    LIZJ(awemes, AFLambdaS362S0000000_9.get$arr$(161));
                    int i2 = 0;
                    for (Aweme aweme6 : awemes) {
                        if (aweme6.getAwemeType() == 161) {
                            ChanFeedVideoStruct chanFeedVideoStruct7 = aweme6.chanFeedVideo;
                            if (chanFeedVideoStruct7 != null) {
                                str = chanFeedVideoStruct7.type;
                            } else {
                                str = null;
                            }
                            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                if (i2 <= 0) {
                                    return;
                                }
                                Aweme aweme7 = awemes.get(i2);
                                awemes.remove(aweme7);
                                awemes.add(0, aweme7);
                                C1B48.LIZ(BannerDataError.BIG_BANNER_NOT_FIRST, aweme7.getAid(), aweme7.getRequestId());
                                return;
                            }
                        }
                        i2++;
                    }
                }
            };
        } else {
            c1b4j = new C1B4J() { // from class: X.1B4D
                public boolean LIZ = true;

                /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
                @Override // X.C1B4J
                public final void LIZIZ(RefreshSource refreshSource, List<Aweme> awemes) {
                    Intrinsics.checkNotNullParameter(refreshSource, "refreshSource");
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    int i = C1B4G.LIZ[refreshSource.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            MLChannelFirstBannerUtils.LJIIIIZZ(awemes);
                            return;
                        }
                        return;
                    }
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        if (!MLVBannerListExp.LIZLLL() && (CacheSetting.LIZ().LJI() || MLChannelCacheCategoryOpt.LIZ().LJJ())) {
                            return;
                        } else {
                            callResult.value = Unit.INSTANCE;
                        }
                    }
                    callScope.getCallResult();
                    MLChannelFirstBannerUtils.LJIIIIZZ(awemes);
                }

                @Override // X.C1B4J
                public final void LIZ(LoadMoreSource loadMoreSource, List<Aweme> awemes) {
                    boolean z;
                    boolean z2;
                    Intrinsics.checkNotNullParameter(loadMoreSource, "loadMoreSource");
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    if (loadMoreSource == LoadMoreSource.NORMAL_REQ && this.LIZ) {
                        boolean z3 = false;
                        this.LIZ = false;
                        if (MLChannelFirstBannerUtils.LIZLLL() && MLChannelFirstBannerUtils.LIZ != null && !awemes.isEmpty() && MLChannelFirstBannerUtils.LJFF() == 3) {
                            if (MLChannelFirstBannerUtils.LJIIL(MLChannelFirstBannerUtils.LIZ)) {
                                if (C1688430tvi.LIZJ((Aweme) CollectionsKt___CollectionsKt.getOrNull(awemes, 0))) {
                                    Aweme aweme = MLChannelFirstBannerUtils.LIZ;
                                    Intrinsics.checkNotNull(aweme);
                                    awemes.add(1, aweme);
                                    return;
                                } else {
                                    Aweme aweme2 = MLChannelFirstBannerUtils.LIZ;
                                    Intrinsics.checkNotNull(aweme2);
                                    awemes.add(0, aweme2);
                                    return;
                                }
                            }
                            return;
                        }
                        Logger logger = Logger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("processFirstBanner PACKER--return for:\ndisable show banner is ");
                        sb.append(!MLChannelFirstBannerUtils.LIZLLL());
                        sb.append("\nfirstBannerData-null is ");
                        if (MLChannelFirstBannerUtils.LIZ == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        sb.append("\nsourceEmpty is ");
                        if (awemes.isEmpty()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        sb.append(z2);
                        sb.append("\nshowStrategy = ");
                        if (MLChannelFirstBannerUtils.LJFF() != 3) {
                            z3 = true;
                        }
                        sb.append(z3);
                        logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb));
                    }
                }
            };
        }
        c1b4jArr[2] = c1b4j;
        c1b4jArr[3] = new C1B4J() { // from class: X.1B4K
            @Override // X.C1B4J
            public final void LIZ(LoadMoreSource loadMoreSource, List<Aweme> awemes) {
                Intrinsics.checkNotNullParameter(loadMoreSource, "loadMoreSource");
                Intrinsics.checkNotNullParameter(awemes, "awemes");
            }

            @Override // X.C1B4J
            public final void LIZIZ(RefreshSource refreshSource, List<Aweme> awemes) {
                int iIntValue;
                int iIntValue2;
                boolean z;
                UrlModel urlModel;
                ChanFeedVideoStruct chanFeedVideoStruct;
                UrlModel urlModel2;
                Integer height;
                UrlModel urlModel3;
                Integer width;
                Intrinsics.checkNotNullParameter(refreshSource, "refreshSource");
                Intrinsics.checkNotNullParameter(awemes, "awemes");
                Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemes);
                if (aweme != null) {
                    boolean z2 = false;
                    if ((!PageLayoutSetting.LJFF() && !PageLayoutSetting.LIZIZ() && !PageLayoutSetting.LIZJ()) || !C1688430tvi.LJ(aweme)) {
                        return;
                    }
                    if (CardClickGuideTask.b.LJII()) {
                        aweme.putOtherParams("ML_VIDEO_CLICK_GUIDE", Boolean.TRUE);
                        C1355200lGF.LIZIZ(aweme, true);
                        return;
                    }
                    if (!((Boolean) MLChannelCardAutoPlay.LIZ.getValue()).booleanValue()) {
                        return;
                    }
                    ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
                    if (chanFeedVideoStruct2 != null && chanFeedVideoStruct2.guideForbidden) {
                        return;
                    }
                    C1BCM.LJIJJLI(aweme, true);
                    aweme.putOtherParams("ML_VIDEO_AUTOPLAY", Boolean.TRUE);
                    ChanFeedVideoStruct chanFeedVideoStruct3 = aweme.chanFeedVideo;
                    if (chanFeedVideoStruct3 != null && (urlModel3 = chanFeedVideoStruct3.smallCardUrl) != null && (width = urlModel3.getWidth()) != null) {
                        iIntValue = width.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    ChanFeedVideoStruct chanFeedVideoStruct4 = aweme.chanFeedVideo;
                    if (chanFeedVideoStruct4 != null && (urlModel2 = chanFeedVideoStruct4.smallCardUrl) != null && (height = urlModel2.getHeight()) != null) {
                        iIntValue2 = height.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (iIntValue < iIntValue2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Integer num = aweme.horizontalType;
                    if (num != null && num.intValue() == 1) {
                        z2 = true;
                    }
                    if (!z || !z2 || (urlModel = aweme.mediumAiCoverSmall) == null || (chanFeedVideoStruct = aweme.chanFeedVideo) == null) {
                        return;
                    }
                    chanFeedVideoStruct.smallCardUrl = urlModel;
                }
            }
        };
        return CollectionsKt__CollectionsKt.listOf((Object[]) c1b4jArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        try {
            PreloadRepository preloadRepository = PreloadRepository.LIZ;
            boolean zLIZJ = MLChannelPreloadOpt.LIZ().LIZJ();
            preloadRepository.getClass();
            return PreloadRepository.LIZ(zLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.rep.PreloadRepository$firstFeedParams$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("firstFeedParams 错误 error: ");
            sb.append(e.getMessage());
            C21331418Td.LJFF(StringBuilderCache.release(sb));
            return new Pair(new OutFlowParams(0), new C2202831B3e(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap()));
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        int i = 0;
        try {
            PreloadRepository.LIZ.getClass();
            return PreloadRepository.LIZ(false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.rep.PreloadRepository$firstFeedParamsUg$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("firstFeedParamsUg 错误 error: ");
            sb.append(e.getMessage());
            C21331418Td.LJFF(StringBuilderCache.release(sb));
            return new Pair(new OutFlowParams(i), new C2202831B3e(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap()));
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IPaymentInjectNetworkService iPaymentInjectNetworkServiceLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentInjectNetworkService.class, false);
        if (serviceFromMap != null) {
            iPaymentInjectNetworkServiceLIZ = (IPaymentInjectNetworkService) serviceFromMap;
        } else {
            iPaymentInjectNetworkServiceLIZ = PaymentInjectNetworkService.LIZ();
        }
        sb.append(iPaymentInjectNetworkServiceLIZ.getDomain());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("live host domain is ");
        sb2.append(strRelease);
        ALog.i("PaymentADChargeAPI", StringBuilderCache.release(sb2));
        return (PaymentADChargeAPI.API) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(strRelease).addInterceptor(new AdChargeLogIdInterceptor()).build().create(PaymentADChargeAPI.API.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        int playletTabCacheDuration = PlayletTabColdStartFetchExp.LIZ().getPlayletTabCacheDuration() * 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/aweme/v1/series/tab/window/ && uid=");
        sb.append(AccountProxyService.userService().getCurUserId());
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(playletTabCacheDuration, 0, 1, StringBuilderCache.release(sb), 2));
        iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        return (PlayletTabSkyWindowApi) iBuilderCreateBuilder.build().create(PlayletTabSkyWindowApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        int playletTabCacheDuration = PlayletTabColdStartFetchExp.LIZ().getPlayletTabCacheDuration() * 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/aweme/v1/series/aweme/feed/ && uid=");
        sb.append(AccountProxyService.userService().getCurUserId());
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(playletTabCacheDuration, 0, 1, StringBuilderCache.release(sb), 2));
        iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        return (PlayletTabFeedApi) iBuilderCreateBuilder.build().create(PlayletTabFeedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        int playletTabCacheDuration = PlayletTabColdStartFetchExp.LIZ().getPlayletTabCacheDuration() * 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/aweme/v1/series/tab/window/ && uid=");
        sb.append(AccountProxyService.userService().getCurUserId());
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(playletTabCacheDuration, 0, 1, StringBuilderCache.release(sb), 2));
        iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        return (PlayletTabSkyWindowApi) iBuilderCreateBuilder.build().create(PlayletTabSkyWindowApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z;
        boolean zLJFF = DspBaseHelper.LJIIJ().LJFF(false);
        if (GuideUseLunaUtils.LJ == null) {
            GuideUseLunaUtils.LJ = Integer.valueOf(C2201991Azy.LIZJ().LIZ("luna_install_status", 0));
        }
        Integer num = GuideUseLunaUtils.LJ;
        if (num != null && zLJFF == num.intValue()) {
            z = false;
            if (zLJFF) {
            }
            return Unit.INSTANCE;
        }
        z = true;
        if (System.currentTimeMillis() - C2201991Azy.LIZJ().LIZIZ("luna_install_status_time_ms", 0L) > DspMusicSettings.LJIIJ().LJFF().LJIIJ() * 1000 * 60 * 60 * 24 || z) {
            C2201991Azy.LIZJ().LJII("luna_install_status_time_ms", System.currentTimeMillis());
            C2201991Azy.LIZJ().LJI("luna_install_status", zLJFF ? 1 : 0);
            GuideUseLunaUtils.LJ = Integer.valueOf(zLJFF ? 1 : 0);
            DspBaseHelper.LJIIJ().LJ();
            C02GB c02gb = C02GB.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("install_luna_status", DspBaseHelper.LJIIJ().LJFF(false) ? 1 : 0);
            c02gb.onEvent("update_luna_install_status", eventMapBuilderNewBuilder.builder());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = PadDYMLOptExperiment.LIZ;
        C1B4Y c1b4y = (C1B4Y) aBManager.getValueSafely(true, "pad_dy_ui_opt", 31744, C1B4Y.class, null);
        if (c1b4y == null) {
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            if (iPadCommonServiceDelegate.isPad()) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult();
                    if (iPadCommonServiceDelegate.isPad()) {
                        return new C1B4Y(true, 14, 12, true, true, false, 12, 12, 6, 12, true, 1, true, false, 15);
                    }
                    return new C1B4Y(false, 24, 12, false, false, false, 5, 0, 0, 30, false, 0, false, false, 15);
                }
                callScope.getCallResult();
                throw new KotlinNothingValueException();
            }
            return new C1B4Y(false, 24, 12, false, false, false, 5, 0, 0, 30, false, 0, false, false, 15);
        }
        return c1b4y;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS344S0000000_46 aFLambdaS344S0000000_46) {
        boolean z = false;
        if (MLChannelFirstBannerUtils.LIZLLL()) {
            C1B4M c1b4mLJI = MLChannelFirstBannerUtils.LJI();
            if (c1b4mLJI != null) {
                MLChannelFirstBannerUtils.LIZIZ("read_banner_in_keva_with_data", "");
                if (Keva.getRepo("keva_banner_card_repo").getBoolean("keva_banner_has_closed_key", false)) {
                    MLChannelFirstBannerUtils.LIZIZ("close_banner", "");
                } else {
                    if (c1b4mLJI.LJIIIIZZ() == 2 && !DateUtils.LJI(System.currentTimeMillis(), Keva.getRepo("keva_banner_card_repo").getLong("keva_banner_show_time_key", 0L))) {
                        MLChannelFirstBannerUtils.LJIJI(1);
                    }
                    int iLJII = MLChannelFirstBannerUtils.LJII();
                    if (c1b4mLJI.LJIIIIZZ() < 1 || c1b4mLJI.LJIIIIZZ() > 3 || ((c1b4mLJI.LJIIIIZZ() == 1 && iLJII > 1) || ((c1b4mLJI.LJIIIIZZ() == 2 && iLJII > ((Number) MLVideoBannerBigShowCntMax.LIZ.getValue()).intValue()) || (c1b4mLJI.LJIIIIZZ() == 3 && iLJII > 1)))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("strategy_");
                        sb.append(c1b4mLJI.LJIIIIZZ());
                        sb.append("_cur_");
                        sb.append(iLJII);
                        MLChannelFirstBannerUtils.LIZIZ("show_banner_max", StringBuilderCache.release(sb));
                    } else {
                        long j = 1000;
                        if (c1b4mLJI.LJIIJJI() <= System.currentTimeMillis() / j && c1b4mLJI.LJFF() >= System.currentTimeMillis() / j) {
                            if (c1b4mLJI.LIZLLL() == null && c1b4mLJI.LJIIIZ() == null) {
                                MLChannelFirstBannerUtils.LIZIZ("cover_null", "");
                            } else {
                                Aweme aweme = new Aweme();
                                aweme.setAid(c1b4mLJI.LIZIZ());
                                aweme.setDesc(c1b4mLJI.LJ());
                                ChanFeedVideoStruct chanFeedVideoStruct = new ChanFeedVideoStruct();
                                chanFeedVideoStruct.type = c1b4mLJI.LIZ();
                                chanFeedVideoStruct.source = c1b4mLJI.LJIIL();
                                if (Intrinsics.areEqual(chanFeedVideoStruct.type, ProfileManager.VERSION)) {
                                    chanFeedVideoStruct.bigCardUrl = c1b4mLJI.LIZLLL();
                                } else {
                                    UrlModel urlModelLIZIZ = null;
                                    if (!PageLayoutSetting.LJFF() && !PageLayoutSetting.LIZJ()) {
                                        C1B4N c1b4nLJIIIZ = c1b4mLJI.LJIIIZ();
                                        if (c1b4nLJIIIZ != null) {
                                            urlModelLIZIZ = c1b4nLJIIIZ.LIZ();
                                        }
                                        chanFeedVideoStruct.smallCardUrl = urlModelLIZIZ;
                                    } else {
                                        C1B4N c1b4nLJIIIZ2 = c1b4mLJI.LJIIIZ();
                                        if (c1b4nLJIIIZ2 != null) {
                                            urlModelLIZIZ = c1b4nLJIIIZ2.LIZIZ();
                                        }
                                        chanFeedVideoStruct.smallCardUrl = urlModelLIZIZ;
                                    }
                                }
                                aweme.chanFeedVideo = chanFeedVideoStruct;
                                aweme.mlVideoBannerStruct = MapsKt__MapsKt.mapOf(TuplesKt.to("showStrategy", String.valueOf(c1b4mLJI.LJIIIIZZ())), TuplesKt.to("videoSource", String.valueOf(c1b4mLJI.LJIIL())), TuplesKt.to("configSource", String.valueOf(c1b4mLJI.LIZJ())), TuplesKt.to("landingSchema", c1b4mLJI.LJI()), TuplesKt.to("configId", c1b4mLJI.LIZIZ()), TuplesKt.to("spotKey", c1b4mLJI.LJIIJ()), TuplesKt.to("showActivityTags", String.valueOf(c1b4mLJI.LJII())));
                                MLChannelFirstBannerUtils.LIZ = aweme;
                                Keva.getRepo("keva_banner_card_repo").storeLong("keva_banner_show_time_key", System.currentTimeMillis());
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("curShowCnt_");
                                sb2.append(MLChannelFirstBannerUtils.LJII());
                                sb2.append("_maxCnt_");
                                sb2.append(((Number) MLVideoBannerBigShowCntMax.LIZ.getValue()).intValue());
                                MLChannelFirstBannerUtils.LIZIZ("should_show", StringBuilderCache.release(sb2));
                                z = true;
                            }
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("start_");
                            sb3.append(c1b4mLJI.LJIIJJI());
                            sb3.append("_end_");
                            sb3.append(c1b4mLJI.LJFF());
                            MLChannelFirstBannerUtils.LIZIZ("time_invalid", StringBuilderCache.release(sb3));
                        }
                    }
                }
            } else {
                MLChannelFirstBannerUtils.LIZIZ("read_banner_in_keva_null", "");
            }
        }
        return Boolean.valueOf(z);
    }
}
