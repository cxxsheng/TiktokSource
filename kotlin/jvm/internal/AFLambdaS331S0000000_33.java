package kotlin.jvm.internal;

import X.AbstractC1681100tjt;
import X.AbstractC1698820uCT;
import X.AbstractC2204171B8i;
import X.C07GR;
import X.C09B3;
import X.C0XUJ;
import X.C1349370l6q;
import X.C14HE;
import X.C1653580t1V;
import X.C1653700t1h;
import X.C1654340t2j;
import X.C1654370t2m;
import X.C1654390t2o;
import X.C1655420t4T;
import X.C1659020tAH;
import X.C1659650tBI;
import X.C1663310tHC;
import X.C1663400tHL;
import X.C1664480tJ5;
import X.C1664560tJD;
import X.C1665000tJv;
import X.C1668110tOw;
import X.C1670370tSa;
import X.C1670810tTI;
import X.C1671890tV2;
import X.C1671930tV6;
import X.C1672490tW0;
import X.C1672580tW9;
import X.C1672910tWg;
import X.C1673870tYE;
import X.C1673880tYF;
import X.C1674110tYc;
import X.C1674780tZh;
import X.C1675180taL;
import X.C1675490taq;
import X.C1676110tbq;
import X.C1676500tcT;
import X.C1676870td4;
import X.C1678420tfZ;
import X.C1679360th5;
import X.C1679450thE;
import X.C1679460thF;
import X.C1679520thL;
import X.C1679540thN;
import X.C1679580thR;
import X.C1680060tiD;
import X.C1681350tkI;
import X.C1681490tkW;
import X.C1681500tkX;
import X.C1681540tkb;
import X.C1681680tkp;
import X.C1681750tkw;
import X.C1681870tl8;
import X.C1683240tnL;
import X.C1686030trq;
import X.C1686800tt5;
import X.C1687280ttr;
import X.C1687510tuE;
import X.C1687990tv0;
import X.C1688000tv1;
import X.C1688010tv2;
import X.C1688020tv3;
import X.C1688030tv4;
import X.C1688050tv6;
import X.C1688090tvA;
import X.C1688270tvS;
import X.C1688280tvT;
import X.C1688290tvU;
import X.C1688920twV;
import X.C1691600u0p;
import X.C1692420u29;
import X.C1692840u2p;
import X.C1692850u2q;
import X.C1693000u35;
import X.C1693010u36;
import X.C1693240u3T;
import X.C1693380u3h;
import X.C1693610u44;
import X.C1693920u4Z;
import X.C1694250u56;
import X.C1694280u59;
import X.C1694690u5o;
import X.C1695540u7B;
import X.C1695750u7W;
import X.C1695780u7Z;
import X.C1695960u7r;
import X.C1696280u8N;
import X.C1697380uA9;
import X.C1697390uAA;
import X.C1697400uAB;
import X.C1697460uAH;
import X.C1697660uAb;
import X.C1697790uAo;
import X.C1698320uBf;
import X.C1700090uEW;
import X.C1700690uFU;
import X.C1701150uGE;
import X.C1701170uGG;
import X.C1701260uGP;
import X.C19591011e5;
import X.C1BKR;
import X.C1IIL;
import X.C20278314Gc;
import X.C2048207tV;
import X.C217800lx;
import X.C2237021CaH;
import X.C2253641D2p;
import X.C2293851Ejk;
import X.C2319031FjG;
import X.C23573095k;
import X.C2384211IEu;
import X.C408270Fss;
import X.C526090KdQ;
import X.C776330UQq;
import X.C841830WtW;
import X.C853520XTn;
import X.C887703Se;
import X.InterfaceC1319060kJx;
import X.InterfaceC1659850tBc;
import X.InterfaceC1664920tJn;
import X.InterfaceC1679430thC;
import X.InterfaceC20106713f4;
import X.InterfaceC20107113f8;
import X.InterfaceC20107713fE;
import X.InterfaceC20188313sE;
import X.InterfaceC2137908Ja;
import X.InterfaceC2203341B5d;
import X.InterfaceC848430X9y;
import X.InterpolatorC836940Wld;
import Y.AObjectS144S0100000_4;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.palette.graphics.Palette;
import androidx.palette.graphics.Target;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconHelper;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SettingsEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.ab.FlowPageBackGestureConfig;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailCropExperiment;
import com.bytedance.ies.ugc.aweme.ab.SlidesDragEnablePageConfig;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LRULinkedHashMap;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.photos.ab.Config;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoBgColorPerfOpt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosDetailCropAdjustAB;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesFeedAlignAndDescConfigHelper;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesSmartPlayTimePreloadAB;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesSmartScrollSpeedPreloadAB;
import com.bytedance.ies.ugc.aweme.photos.log.config.PhotosChainLogConfig;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.detail.PlayletApiHelper;
import com.ss.android.ugc.aweme.ad.feed.setting.WeakStyleComponentShowPositionExp;
import com.ss.android.ugc.aweme.adaptation.FeedAdaptationVnGaussianConfig;
import com.ss.android.ugc.aweme.adaptation.OcrPileAdaptationVnGaussianConfig;
import com.ss.android.ugc.aweme.aggregation.mix.experiment.MultiSectionConfig;
import com.ss.android.ugc.aweme.aggregation.mix.experiment.PinchViewMultiSectionConfigSetting;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlayHelper;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.base.experiment.SearchSlidesPicPosFix;
import com.ss.android.ugc.aweme.base.experiment.SearchSlidesVideoPlayFinishFix;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.VideoSurfaceOptPresenter;
import com.ss.android.ugc.aweme.commercialize.ab.AdQuickSlideExpII;
import com.ss.android.ugc.aweme.commercialize.ab.SoftAdVideoContinuePlayConfig;
import com.ss.android.ugc.aweme.commercialize.ab.SoftAdVideoContinuePlayExp;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonChangeColorExp;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdPageObserverService;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdPageObserverImpl;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.ab.TimingClosePlayActionAB;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.playcontroller.business.ListeningAwemePlayAction;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.playcontroller.business.LivePlayAction;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOptConfigExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayDiskCacheExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayFirstVideoOpt;
import com.ss.android.ugc.aweme.control.speed.experiment.FeedLongPressHapticConfigAb;
import com.ss.android.ugc.aweme.control.speed.experiment.LongPressFastSpeedToastStyle;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeQuickModuleDegradeExp;
import com.ss.android.ugc.aweme.degrade.experiment.FeedModuleInitDelayExp;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.exp.EntFromGroupIdOptEnable;
import com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp;
import com.ss.android.ugc.aweme.exp.LVideoPaySetting;
import com.ss.android.ugc.aweme.exp.PaymentCheckRightStatusEnable;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimize;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.exp.PlayletInnerFpsOptExperiment;
import com.ss.android.ugc.aweme.exp.PlayletInsertAdPreloadExp;
import com.ss.android.ugc.aweme.exp.PlayletPerfDegradeExp;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings;
import com.ss.android.ugc.aweme.exp.PlayletSchemaKeyConfig;
import com.ss.android.ugc.aweme.exp.PlayletSchemaKeyWhitelistSetting;
import com.ss.android.ugc.aweme.exp.RevenueVipVideoWeakenJoinTagExp;
import com.ss.android.ugc.aweme.experiment.CompilationScaleVideoExp;
import com.ss.android.ugc.aweme.experiment.FeedPlayEventOnDemandExp;
import com.ss.android.ugc.aweme.experiment.FeedSelectLiveDataOptAB;
import com.ss.android.ugc.aweme.experiment.FollowFeedTabPinTopExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.HpC2FeedAnimationOpt;
import com.ss.android.ugc.aweme.experiment.LLMRecommendFeedbackCardExp;
import com.ss.android.ugc.aweme.experiment.MultiPoolRecycleWhenDestroyOpt;
import com.ss.android.ugc.aweme.experiment.PlaySpeedInheritExperienceOpt;
import com.ss.android.ugc.aweme.experiment.QuickFrameworkOptAB;
import com.ss.android.ugc.aweme.experiment.SeekBarResetDragSettings;
import com.ss.android.ugc.aweme.experiment.SeekBarUiLighterAB;
import com.ss.android.ugc.aweme.experiment.ViewPagerPrefetchOptAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchPodcastToastSettings;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRealTimeApi;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardComponentLoadOptimize;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLargeFontAdaptionBlackList;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTrackAddParamConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckRecoverExp;
import com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckUnselectedExp;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuParams;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuStyle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.playlet.DPPPlayletDescPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.theme.DetailPagePanelTheme;
import com.ss.android.ugc.aweme.feed.experiment.DoubleClickTouchEventSendExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedVideoBottomChapterSettings;
import com.ss.android.ugc.aweme.feed.experiment.GlobalPopupInterceptStartPlayExperiment;
import com.ss.android.ugc.aweme.feed.experiment.WidgetContainerLogTrace;
import com.ss.android.ugc.aweme.feed.helper.RelatedVideoSmartPreloadHelper;
import com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener;
import com.ss.android.ugc.aweme.feed.long_press.ab.LongPressPanelLaunchOpt;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalBottomTipsExp;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalFastSpeedExp;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalItemsExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelSpeedOptimize;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumeHttpClient;
import com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumeLongConnClient;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeNewManager;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayConfig;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeGeneralSearchExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.CleanTiming;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.FeedScrollWidgetOpt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.ShowTiming;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPEnablePhotoExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PhonePIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.BottomTabScrollExperiment;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarHotZoneSetting;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarLongPressAB;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarThumbPreviewMode;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.SeekBarPreciseAdjustment;
import com.ss.android.ugc.aweme.feed.utils.FeedCacheReportAB;
import com.ss.android.ugc.aweme.feed.utils.ScrollDetector;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.horizon.ab.BlurHashMetaDataSetting;
import com.ss.android.ugc.aweme.horizon.ab.PhotosBlurHashAB;
import com.ss.android.ugc.aweme.horizon.experiment.ExpData;
import com.ss.android.ugc.aweme.horizon.experiment.ImageBitrate;
import com.ss.android.ugc.aweme.horizon.experiment.ImageBitrateSettings;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosFpsOptAB;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosFpsOptConfig;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosSharpAB;
import com.ss.android.ugc.aweme.horizon.experiment.PreloadConfig;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesPreloadConfig;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesPreloadConfigExperiment;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesPreloadSetting;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareIconFlipExp;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.jingxuan.core.settings.JXVideoHolderDiffStructSceneSettings;
import com.ss.android.ugc.aweme.juggle.ab.FeedColouringConfig;
import com.ss.android.ugc.aweme.juggle.ab.FeedColouringExperiment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.util.ViewModelStoreOwnerDelegate;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.listen.ListenAwemeServiceImpl;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.services.entertainment.IEntertainmentDebugUIService;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeDanmakuModuleKt;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.longvideonew.SeekBarSystemExclusionAb;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoCollectLandingExp;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoDescFix;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoHighlightsBubble;
import com.ss.android.ugc.aweme.longvideoplus.feed.utils.LongVideoHighlightPopDebug;
import com.ss.android.ugc.aweme.longvideoplus.highlights.LongVideoHighlightPanelDisableRebuild;
import com.ss.android.ugc.aweme.longvideoplus.highlights.LongVideoHighlightPanelHeight;
import com.ss.android.ugc.aweme.longvideoplus.settings.LongVideoAutoPlayNextSetting;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameConfig;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameUiConfig;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameUiConfigSettings;
import com.ss.android.ugc.aweme.mix.api.MixWatchedReportApi;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlayableCardMuteSettings;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.CancelReason;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardSectionLocationExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt2;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLDetailPageOptConfigExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerTypeSkipFilter;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PlayableCoverOptSettings;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.dislike.DislikePresenter;
import com.ss.android.ugc.aweme.ml.video.network.EpisodeMetaApi;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerProgressExperiments;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerSetSurfacePlayRequestExp;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerStopInterceptorExperiments;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelLargeCardStopOnViewGoneExperiments;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelVideoPreLoadExperiments;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelVideoSuperResolutionExperiments;
import com.ss.android.ugc.aweme.o.pip.OIPiPService;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFixAutoPlayModeExperiment;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLandscapeInterceptExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.payment.experiment.ChargeVideoTypeDeleteOpenAB;
import com.ss.android.ugc.aweme.payment.experiment.EntBillSchemaKeyWords;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentMultipleOrderRefresh;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentRefreshAwemeSettings;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentViewHolderSelectedExperiment;
import com.ss.android.ugc.aweme.payment.experiment.IAAContinuePlayRegisterFix;
import com.ss.android.ugc.aweme.payment.experiment.IAARefreshTimeOptimize;
import com.ss.android.ugc.aweme.payment.experiment.IAPBillPagePreCacheConfig;
import com.ss.android.ugc.aweme.payment.experiment.LongVideoAdUISetting;
import com.ss.android.ugc.aweme.payment.experiment.LynxViewPreloadExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PaymentMonitorStrategySetting;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPlayMonitorEnable;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPlayMonitorStackTraceSetting;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PlayletIAAPreloadExp;
import com.ss.android.ugc.aweme.payment.experiment.PlayletIAAUISetting;
import com.ss.android.ugc.aweme.payment.experiment.PlayletSpringFestivalSetting;
import com.ss.android.ugc.aweme.payment.experiment.PreviousPageListForLvAutoOpenOrder;
import com.ss.android.ugc.aweme.payment.mix.MixPaymentSetting;
import com.ss.android.ugc.aweme.payment.settings.IAPAutoUnlockSetting;
import com.ss.android.ugc.aweme.payment.util.TraceMonitorConfigSetting;
import com.ss.android.ugc.aweme.pinch.independency.experiment.PinchStablePageSetting;
import com.ss.android.ugc.aweme.pinch.pip.experiment.FeedPIPGuideCloseSetting;
import com.ss.android.ugc.aweme.player.VideoPlayManager;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletAutoPlayTimeConfig;
import com.ss.android.ugc.aweme.playlet.exp.PlayletCleanModeForNoPreviewExp;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletFeedFreeBtnPreload;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletInnerRequestParamsFix;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletInnerRequestRetry;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesCollectGuideExperiment;
import com.ss.android.ugc.aweme.playlet.feed.bottom.SeriesBarNativeEnable;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.schedule.PlayletBootSchedule;
import com.ss.android.ugc.aweme.playlet.service.PlayletDataService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.setting.PlayletAdDuplicateExperiment;
import com.ss.android.ugc.aweme.playlet.setting.PlayletAutoPlayAllowOpt;
import com.ss.android.ugc.aweme.playlet.setting.PlayletBlackScreenFixSetting;
import com.ss.android.ugc.aweme.playlet.setting.PlayletChooseEpisodePreRenderExp;
import com.ss.android.ugc.aweme.playlet.setting.PlayletEnterPagePreloadExpV2;
import com.ss.android.ugc.aweme.playlet.setting.PlayletOuterPreloadSetting;
import com.ss.android.ugc.aweme.playlet.setting.SeriesRelatedTagTypeSetting;
import com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescPopDataSetting;
import com.ss.android.ugc.aweme.playlet.videodetail.reportapi.ReportHistoryApi;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceResumePortraitDialog;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceResumeSearchDialog;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.slides.experiment.MultiStorySlidesPlayDurationExperiment;
import com.ss.android.ugc.aweme.slides.experiment.MultiStorySlidesScrollDurationExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.util.IMusicCreationGuideManagerService;
import com.ss.android.ugc.aweme.util.MusicCreationGuideManagerDouyinSingleton;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS177S0101000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes28.dex */
public class AFLambdaS331S0000000_33 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(816);
    public final int $t;

    public static AFLambdaS331S0000000_33 get$arr$(int i) {
        AFLambdaS331S0000000_33 aFLambdaS331S0000000_33 = (AFLambdaS331S0000000_33) arr$.get(i);
        if (aFLambdaS331S0000000_33 != null) {
            return aFLambdaS331S0000000_33;
        }
        arr$.compareAndSet(i, null, new AFLambdaS331S0000000_33(i));
        return (AFLambdaS331S0000000_33) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new Consumer() { // from class: X.0tcc
            /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
            @Override // io.reactivex.functions.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(java.lang.Object r7) {
                /*
                    r6 = this;
                    X.0tcZ r7 = (X.C1676560tcZ) r7
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "event: "
                    r1.append(r0)
                    int r0 = r7.LIZ
                    r1.append(r0)
                    java.lang.String r0 = ", aid="
                    r1.append(r0)
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZIZ
                    r5 = 0
                    if (r0 == 0) goto Lba
                    java.lang.String r0 = r0.getAid()
                L1e:
                    r1.append(r0)
                    java.lang.String r0 = ", extra="
                    r1.append(r0)
                    java.lang.Object r0 = r7.LIZJ
                    r1.append(r0)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    int r0 = r7.LIZ
                    r3 = 5
                    r4 = 2
                    if (r4 != r0) goto L45
                    java.lang.Object r1 = r7.LIZJ
                    if (r1 == 0) goto L45
                    boolean r0 = r1 instanceof java.lang.Integer
                    if (r0 == 0) goto L44
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r0 = r1.intValue()
                    if (r3 == r0) goto L45
                L44:
                    return
                L45:
                    int r1 = r7.LIZ
                    r0 = 4
                    if (r0 == r1) goto L44
                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = r7.LIZIZ
                    if (r2 == 0) goto L44
                    r0 = 1
                    if (r0 != r1) goto L65
                    X.0tcd r0 = com.ss.android.ugc.aweme.profile.experiment.OtherProfilePredictOpt.LIZ()
                    if (r0 == 0) goto Lb8
                    boolean r0 = r0.LJFF()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L5f:
                    boolean r0 = X.C098S.LIZIZ(r0)
                    if (r0 != 0) goto Lae
                L65:
                    int r0 = r7.LIZ
                    if (r4 != r0) goto L7d
                    X.0tcd r0 = com.ss.android.ugc.aweme.profile.experiment.OtherProfilePredictOpt.LIZ()
                    if (r0 == 0) goto Lb6
                    boolean r0 = r0.LIZLLL()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L77:
                    boolean r0 = X.C098S.LIZIZ(r0)
                    if (r0 != 0) goto Lae
                L7d:
                    int r1 = r7.LIZ
                    r0 = 3
                    if (r0 != r1) goto L96
                    X.0tcd r0 = com.ss.android.ugc.aweme.profile.experiment.OtherProfilePredictOpt.LIZ()
                    if (r0 == 0) goto Lb4
                    boolean r0 = r0.LIZ()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L90:
                    boolean r0 = X.C098S.LIZIZ(r0)
                    if (r0 != 0) goto Lae
                L96:
                    int r0 = r7.LIZ
                    if (r3 != r0) goto L44
                    X.0tcd r0 = com.ss.android.ugc.aweme.profile.experiment.OtherProfilePredictOpt.LIZ()
                    if (r0 == 0) goto La8
                    boolean r0 = r0.LJ()
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
                La8:
                    boolean r0 = X.C098S.LIZIZ(r5)
                    if (r0 == 0) goto L44
                Lae:
                    int r0 = r7.LIZ
                    com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper.LJIIIZ(r0, r2)
                    return
                Lb4:
                    r0 = r5
                    goto L90
                Lb6:
                    r0 = r5
                    goto L77
                Lb8:
                    r0 = r5
                    goto L5f
                Lba:
                    r0 = r5
                    goto L1e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1676590tcc.accept(java.lang.Object):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC2137908Ja() { // from class: X.0uHE
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                String aid;
                AObjectS144S0100000_4 aObjectS144S0100000_4 = RelatedVideoSmartPreloadHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAwemeChange(): aid=");
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                StringBuilderCache.release(sb);
                Aweme aweme2 = RelatedVideoSmartPreloadHelper.LIZLLL;
                if (aweme2 == null || !Intrinsics.areEqual(aweme2, aweme)) {
                    RelatedVideoSmartPreloadHelper.LIZJ = true;
                    RelatedVideoSmartPreloadHelper.LIZLLL = null;
                    if (RelatedVideoSmartPreloadHelper.LJ != null) {
                        QmiHandler.removeCallbacksAndMessages2(RelatedVideoSmartPreloadHelper.LJFF, null);
                        RelatedVideoSmartPreloadHelper.LJ = null;
                    }
                    RelatedVideoSmartPreloadHelper.LIZLLL = aweme;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new Consumer() { // from class: X.0tca
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                String aid;
                final Aweme aweme;
                Object obj2;
                Object obj3;
                final C1676560tcZ c1676560tcZ = (C1676560tcZ) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event: ");
                sb.append(c1676560tcZ.LIZ);
                sb.append(", aid=");
                Aweme aweme2 = c1676560tcZ.LIZIZ;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(", extra=");
                sb.append(c1676560tcZ.LIZJ);
                StringBuilderCache.release(sb);
                if (2 == c1676560tcZ.LIZ && (obj3 = c1676560tcZ.LIZJ) != null && (!(obj3 instanceof Integer) || 5 != ((Number) obj3).intValue())) {
                    return;
                }
                if ((4 == c1676560tcZ.LIZ && (obj2 = c1676560tcZ.LIZJ) != null && (!(obj2 instanceof Integer) || 1 != ((Number) obj2).intValue())) || (aweme = c1676560tcZ.LIZIZ) == null) {
                    return;
                }
                if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    RelatedVideoSmartPreloadHelper.LJFF.post(new Runnable() { // from class: X.0tcb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RelatedVideoSmartPreloadHelper.LIZIZ(c1676560tcZ.LIZ, aweme);
                        }
                    });
                } else {
                    RelatedVideoSmartPreloadHelper.LIZIZ(c1676560tcZ.LIZ, aweme);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new Runnable() { // from class: X.0uHH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Aweme aweme = RelatedVideoSmartPreloadHelper.LIZLLL;
                if (aweme != null && Intrinsics.areEqual(aweme, RelatedVideoSmartPreloadHelper.LJ)) {
                    if (aweme.mRelatedVideoSmartClientModel.LIZ()) {
                        RelatedVideoSmartPreloadHelper.LIZJ("bottom_bar", aweme, 0);
                    }
                    if (aweme.mRelatedVideoSmartClientModel.LIZIZ()) {
                        RelatedVideoSmartPreloadHelper.LIZJ("video_title", aweme, 0);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Build.MODEL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return MultiDeviceResumeHttpClient.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS331S0000000_33(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new WeakHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC20106713f4() { // from class: X.0t74
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "CommerceAdComponent";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                if (C1653670t1e.LIZ(aweme) && C1654040t2F.LIZ(aweme)) {
                    return "12";
                }
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                if (C1653670t1e.LIZ(aweme) && C1654040t2F.LIZ(aweme)) {
                    return "32";
                }
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC20107713fE() { // from class: X.0tpZ
            @Override // X.InterfaceC20107713fE
            public final int priority() {
                return 0;
            }

            @Override // X.InterfaceC20107713fE
            public final void LJIILJJIL(Aweme aweme, InterfaceC1685040tqF dPlayerData) {
                Intrinsics.checkNotNullParameter(dPlayerData, "dPlayerData");
                if (SplashAdServices.getSplashAdService().LJJII(aweme)) {
                    dPlayerData.LJJIJIL(true);
                }
            }

            @Override // X.InterfaceC20107713fE
            public final void LJIJJ(Aweme aweme, InterfaceC1685040tqF dPlayerData) {
                Intrinsics.checkNotNullParameter(dPlayerData, "dPlayerData");
                if (SplashAdServices.getSplashAdService().LJJII(aweme)) {
                    dPlayerData.LJJIJIL(true);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return ListenAwemeServiceImpl.LJIILIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("long_press_lock_speed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("pinch_hot_area_opt");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("desktop_float_icon_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return C1BKR.LIZIZ.LJJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("xr_relative_settings");
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new WeakHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateModel$Companion$networkTagProvider$2$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new AlienCardTemplateModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return C1BKR.LIZIZ.LJJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return C1BKR.LIZIZ.LJJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new FeedPlayerWrapperV3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C2Section() { // from class: X.0tri
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsKt.mutableListOf(new AbstractC2204171B8i() { // from class: X.098P
                    public final String LIZ() {
                        LVideoBriefStruct lVideoBriefStruct;
                        AlbumInfoStruct albumInfoStruct;
                        List<Integer> list;
                        Aweme aweme = getAweme();
                        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (list = albumInfoStruct.typeList) != null && list.contains(4)) {
                            return "期";
                        }
                        return "集";
                    }

                    @Override // X.AbstractC2204171B8i
                    public final void onBindData(Aweme aweme) {
                        TextView textView;
                        int i;
                        int i2;
                        LVideoBriefStruct lVideoBriefStruct;
                        AlbumInfoStruct albumInfoStruct;
                        List<Integer> list;
                        LVideoBriefStruct lVideoBriefStruct2;
                        AlbumInfoStruct albumInfoStruct2;
                        String str;
                        LVideoBriefStruct lVideoBriefStruct3;
                        AlbumInfoStruct albumInfoStruct3;
                        LVideoBriefStruct lVideoBriefStruct4;
                        AlbumInfoStruct albumInfoStruct4;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        View rootView = getRootView();
                        if (rootView != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ggo)) != null) {
                            String strRelease = "";
                            if (getAweme() != null) {
                                Aweme aweme2 = getAweme();
                                if (aweme2 != null && (lVideoBriefStruct4 = aweme2.lvideoBrief) != null && (albumInfoStruct4 = lVideoBriefStruct4.albumInfo) != null) {
                                    i = albumInfoStruct4.seqsCount;
                                } else {
                                    i = 0;
                                }
                                Aweme aweme3 = getAweme();
                                if (aweme3 != null && (lVideoBriefStruct3 = aweme3.lvideoBrief) != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null) {
                                    i2 = albumInfoStruct3.episodeUpdateAt;
                                } else {
                                    i2 = 0;
                                }
                                Aweme aweme4 = getAweme();
                                if (aweme4 != null && (lVideoBriefStruct2 = aweme4.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null && (str = albumInfoStruct2.subTitle) != null) {
                                    strRelease = str;
                                }
                                Aweme aweme5 = getAweme();
                                if (aweme5 == null || (lVideoBriefStruct = aweme5.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (list = albumInfoStruct.typeList) == null || !list.contains(1)) {
                                    if (i2 != i && i2 > 0) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("更新至");
                                        sb.append(i2);
                                        sb.append(LIZ());
                                        sb.append(" | ");
                                        sb.append(strRelease);
                                        strRelease = StringBuilderCache.release(sb);
                                    } else if (i2 == i && i2 > 0) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(i2);
                                        sb2.append(LIZ());
                                        sb2.append(" | ");
                                        sb2.append(strRelease);
                                        strRelease = StringBuilderCache.release(sb2);
                                    }
                                }
                            }
                            textView.setText(strRelease);
                            textView.setMaxLines(1);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            if (C2369521HiV.LIZIZ() == DetailPagePanelTheme.NIGHT) {
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                            } else {
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
                            }
                        }
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d085a);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new AbstractC2204171B8i() { // from class: X.0tzd
            /* JADX WARN: Removed duplicated region for block: B:40:0x014b  */
            @Override // X.AbstractC2204171B8i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r12) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 492
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1690860tzd.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C2Section() { // from class: X.0trj
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsKt.mutableListOf(new DPPPlayletDescPresenter());
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d0990);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new AbstractC2204171B8i() { // from class: X.0u9O
            @Override // X.AbstractC2204171B8i
            public final void onCardClick() {
                Aweme aweme;
                SeriesStructV2 seriesStructV2;
                String aid;
                long jLongValue;
                super.onCardClick();
                if (getAweme() != null && (aweme = getAweme()) != null && (seriesStructV2 = aweme.seriesInfo) != null) {
                    Aweme aweme2 = getAweme();
                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                        aid = "";
                    }
                    PlayletServiceProvider playletServiceProvider = PlayletServiceProvider.INSTANCE;
                    if (playletServiceProvider.getPlayletHelper().LJIJ()) {
                        AwemeService.LJIJI().LLIIIZ(getAweme());
                    }
                    PlayletVideoParam playletVideoParam = new PlayletVideoParam();
                    playletVideoParam.setAid(aid);
                    playletVideoParam.setPlayletInfo(seriesStructV2);
                    playletVideoParam.setPreviousPage("recommend_page");
                    playletVideoParam.setFeedGroupIdForPlayletVideo(aid);
                    playletVideoParam.setEnterMethod("feed");
                    playletVideoParam.setShowDialogPlayletList(false);
                    playletVideoParam.setNeedHistory(1);
                    Long l = seriesStructV2.watchedEpisode;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    playletVideoParam.setEnterEpisode(jLongValue);
                    EnterData enterData = new EnterData(null, null, null, null, null, null, null, null, null, null);
                    enterData.setInitalMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("recommend_previous_page", C569080MDn.LIZ(getPageContext()))));
                    enterData.setExtraMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("related_outer_id", aid)));
                    playletVideoParam.setEnterData(enterData);
                    playletServiceProvider.activity().startVideoPlayActivity(getPageContext().getContext(), playletVideoParam, aid);
                }
            }

            @Override // X.AbstractC2204171B8i
            public final void onCardDisplay(CardContextState contextState) {
                Intrinsics.checkNotNullParameter(contextState, "contextState");
                super.onCardDisplay(contextState);
                if (PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIJ()) {
                    C13S7.LJIIJ(512000L, getAweme());
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("digg_recorder");
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("auto_play_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return ListenAwemeServiceImpl.LJIILIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC20106713f4() { // from class: X.0tSo
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "KeepBgPlayComponent";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    if (KeepBgPlayServiceImpl.LJFF().LIZJ() || C1671290tU4.LJIIJJI()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    if (KeepBgPlayServiceImpl.LJFF().LIZJ() || C1671290tU4.LJIIJJI()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("LPPCleanModeKeva", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return LiveOuterService.LLLLLLIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("pad_pip_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("pip_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("pad_auto_play_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("llm_recommend_feedback_card");
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC20106713f4() { // from class: X.0toC
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "SocialComponent";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return C1683800toF.LIZIZ(aweme);
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC20107713fE() { // from class: X.0toB
            @Override // X.InterfaceC20107713fE
            public final int priority() {
                return 0;
            }

            @Override // X.InterfaceC20107713fE
            public final void LJIILJJIL(Aweme aweme, InterfaceC1685040tqF dPlayerData) {
                Intrinsics.checkNotNullParameter(dPlayerData, "dPlayerData");
            }

            @Override // X.InterfaceC20107713fE
            public final void LJIJJ(Aweme aweme, InterfaceC1685040tqF dPlayerData) {
                Intrinsics.checkNotNullParameter(dPlayerData, "dPlayerData");
                if (C1683800toF.LIZIZ(aweme)) {
                    dPlayerData.setMute(true);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return QExecutor.INSTANCE.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return PoiServiceImpl.LLJJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return PoiServiceImpl.LLJJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC1659850tBc() { // from class: X.0t9w
            @Override // X.InterfaceC1659850tBc
            public final boolean LIZ(String eventName, Aweme aweme, InterfaceC20128713ic provider) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(provider, "provider");
                if (Intrinsics.areEqual(eventName, "video_play_finish") && C21629519e6.LJJIJL(aweme)) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C0XUJ(4.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return LiveHostOuterService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC20107113f8() { // from class: X.147s
            @Override // X.InterfaceC20107113f8
            public final boolean LJIIJJI(Fragment fragment) {
                return fragment instanceof InterfaceC202564147r;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC20107113f8
            public final boolean LJIJJLI(Fragment fragment) {
                InterfaceC202564147r interfaceC202564147r;
                if ((fragment instanceof InterfaceC202564147r) && (interfaceC202564147r = (InterfaceC202564147r) fragment) != null) {
                    return interfaceC202564147r.Id();
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC20107113f8
            public final boolean LJJIJIIJIL(Fragment fragment) {
                InterfaceC202564147r interfaceC202564147r;
                if ((fragment instanceof InterfaceC202564147r) && (interfaceC202564147r = (InterfaceC202564147r) fragment) != null) {
                    return interfaceC202564147r.LLLLIIIILLL();
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC20107113f8
            public final void LJJJJI(Fragment fragment) {
                C148R c148r;
                if ((fragment instanceof InterfaceC202564147r) && (c148r = (C148R) fragment) != null) {
                    c148r.Ik();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC20107113f8
            public final boolean LJJIJIL(Fragment fragment, Aweme aweme) {
                InterfaceC202564147r interfaceC202564147r;
                if ((fragment instanceof InterfaceC202564147r) && (interfaceC202564147r = (InterfaceC202564147r) fragment) != null) {
                    return interfaceC202564147r.K6(aweme);
                }
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC20107113f8
            public final C1ISL LJJIIZ(Fragment fragment, Aweme aweme, boolean z) {
                InterfaceC202564147r interfaceC202564147r;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (!(fragment instanceof InterfaceC202564147r) || (interfaceC202564147r = (InterfaceC202564147r) fragment) == null) {
                    return null;
                }
                return interfaceC202564147r.UR(aweme, z);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC20107113f8
            public final long LJJJIL(Fragment fragment, Aweme aweme, boolean z) {
                C148R c148r;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if ((fragment instanceof InterfaceC202564147r) && (c148r = (C148R) fragment) != null) {
                    return c148r.db(aweme, z);
                }
                return 0L;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ExpData expData = C1665000tJv.LIZ;
        return C1665000tJv.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return C1BKR.LIZIZ.LJJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C0XUJ(4.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new ViewModelStore();
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return ListenAwemeServiceImpl.LJIILIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C841830WtW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C0XUJ(4.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C841830WtW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("entertainment_long_video_highlight_pop");
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return PoiServiceImpl.LLJJJJLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1687510tuE(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1676500tcT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC1659850tBc() { // from class: X.0tB4
            @Override // X.InterfaceC1659850tBc
            public final boolean LIZ(String eventName, Aweme aweme, InterfaceC20128713ic provider) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(provider, "provider");
                if (!Intrinsics.areEqual(eventName, "video_play_finish") || aweme == null || aweme.getAwemeType() != 68) {
                    return false;
                }
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new Point();
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new Point();
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC2203341B5d() { // from class: X.1B5W
            @Override // X.InterfaceC2203341B5d
            public final void LIZIZ(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2203341B5d
            public final void LIZ(FragmentActivity activity, String str) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(activity, "activity");
                C1688640tw3 c1688640tw3 = C1B5V.LIZJ;
                if (c1688640tw3 != null && (aweme = c1688640tw3.LIZ) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(str, aid)) {
                    C1B5V.LIZ(CancelReason.SLIDE);
                    return;
                }
                C788130Up6.LIZ.getClass();
                InterfaceC2203371B5g interfaceC2203371B5g = (InterfaceC2203371B5g) C788130Up6.LJFF(InterfaceC2203371B5g.class, activity);
                if (interfaceC2203371B5g == null || !interfaceC2203371B5g.Bz(false)) {
                    return;
                }
                C1B5V.LIZ(CancelReason.AUTO_REFRESH);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new DislikePresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new DislikePresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new Point();
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688090tvA() { // from class: X.0tvC
            @Override // X.C1688090tvA
            public final boolean LJJJI() {
                return C2384211IEu.LIZIZ.LJIIJ(LJIJ().c.getContext());
            }

            @Override // X.C1688090tvA, X.C1688030tv4, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final /* bridge */ /* synthetic */ InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewGroup) {
                return LJIIZILJ(context, viewGroup);
            }

            @Override // X.C1688090tvA, X.C1688030tv4
            /* renamed from: LJJJ */
            public final InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d260d);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688000tv1() { // from class: X.0tvH
            @Override // X.C1688000tv1, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final /* bridge */ /* synthetic */ InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewGroup) {
                return LJIIZILJ(context, viewGroup);
            }

            @Override // X.C1688000tv1
            /* renamed from: LJJJ */
            public final InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1688460tvl interfaceC1688460tvlLJIIZILJ = super.LJIIZILJ(context, viewParent);
                LJIJ().LJIIJ(new InterfaceC1687060ttV() { // from class: X.0hxc
                    @Override // X.InterfaceC1687060ttV
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1687060ttV
                    public final boolean LIZ() {
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        if (DuxWindowAdaptManager.LJI(null).LIZJ >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                            return true;
                        }
                        return false;
                    }
                }, "landscapeSwitchConfigKey");
                return interfaceC1688460tvlLJIIZILJ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688010tv2() { // from class: X.0tvG
            @Override // X.C1688010tv2, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final /* bridge */ /* synthetic */ InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewGroup) {
                return LJIIZILJ(context, viewGroup);
            }

            @Override // X.C1688010tv2
            /* renamed from: LJJJ */
            public final InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1688460tvl interfaceC1688460tvlLJIIZILJ = super.LJIIZILJ(context, viewParent);
                LJIJ().LJIIJ(new InterfaceC1687060ttV() { // from class: X.0hxb
                    @Override // X.InterfaceC1687060ttV
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1687060ttV
                    public final boolean LIZ() {
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        if (DuxWindowAdaptManager.LJI(null).LIZJ >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                            return true;
                        }
                        return false;
                    }
                }, "landscapeSwitchConfigKey");
                return interfaceC1688460tvlLJIIZILJ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688020tv3() { // from class: X.0tvJ
            @Override // X.C1688020tv3, X.InterfaceC1687100ttZ
            public final boolean LJ() {
                return true;
            }

            @Override // X.C1688020tv3, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final /* bridge */ /* synthetic */ InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewGroup) {
                return LJIIZILJ(context, viewGroup);
            }

            @Override // X.C1688020tv3
            /* renamed from: LJJJ */
            public final InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d25c2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1687990tv0() { // from class: X.0tvI
            @Override // X.C1687990tv0, X.InterfaceC1687100ttZ
            public final boolean LJ() {
                return true;
            }

            @Override // X.C1687990tv0, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final /* bridge */ /* synthetic */ InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewGroup) {
                return LJIIZILJ(context, viewGroup);
            }

            @Override // X.C1687990tv0
            /* renamed from: LJJJ */
            public final InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d260a);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688290tvU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688280tvT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688270tvS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688030tv4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688000tv1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688010tv2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC1664920tJn() { // from class: X.0tJm
            public final LRULinkedHashMap<String, Integer> LIZ = new LRULinkedHashMap<>(30);
            public final LRULinkedHashMap<Integer, Integer> LIZIZ = new LRULinkedHashMap<>(12);

            @Override // X.InterfaceC1664920tJn
            public final boolean LJ(C1664940tJp c1664940tJp, String str, InterfaceC1664930tJo container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return false;
            }

            @Override // X.InterfaceC1664920tJn
            public final C1659230tAc LIZ(String str) {
                Integer num = this.LIZ.get(str);
                if (num != null) {
                    int iIntValue = num.intValue();
                    return new C1659230tAc(iIntValue, iIntValue);
                }
                return null;
            }

            @Override // X.InterfaceC1664920tJn
            public final C1659230tAc LIZIZ(Integer num) {
                Integer num2 = this.LIZIZ.get(num);
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    return new C1659230tAc(iIntValue, iIntValue);
                }
                return null;
            }

            @Override // X.InterfaceC1664920tJn
            public final void LJFF(int i) {
                if (this.LIZIZ.containsKey(Integer.valueOf(i))) {
                    this.LIZIZ.remove(Integer.valueOf(i));
                }
            }

            @Override // X.InterfaceC1664920tJn
            public final boolean LIZJ(C1664870tJi params) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(params, "params");
                Config config = C01M3.LIZ;
                List<String> scenes = C01M3.LIZ.getScenes();
                if (scenes == null || scenes.isEmpty() || !CollectionsKt___CollectionsKt.contains(scenes, params.LIZJ) || (aweme = params.LIZIZ) == null) {
                    return false;
                }
                PhotosService photosService = PhotosService.LIZIZ;
                if (photosService.LJIIZILJ(aweme) && !photosService.LJJJ().isSlides(aweme)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1664920tJn
            public final boolean LIZLLL(Bitmap bitmap, String str, InterfaceC1664930tJo container) {
                Intrinsics.checkNotNullParameter(container, "container");
                int iHashCode = 0;
                if (bitmap == null) {
                    return false;
                }
                if (this.LIZ.containsKey(str)) {
                    Integer num = this.LIZ.get(str);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        CoroutinesUtilsKt.LIZIZ(new ALambdaS177S0101000_33(container, iIntValue, 0));
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        LRULinkedHashMap<Integer, Integer> lRULinkedHashMap = this.LIZIZ;
                        View viewT4 = container.T4();
                        if (viewT4 != null) {
                            iHashCode = viewT4.hashCode();
                        }
                        lRULinkedHashMap.put(Integer.valueOf(iHashCode), numValueOf);
                    }
                    return true;
                }
                if (!bitmap.isRecycled()) {
                    Palette.Builder builderFrom = Palette.from(bitmap);
                    builderFrom.LIZIZ();
                    builderFrom.LIZ(Target.LJIIIZ);
                    Palette.Swatch darkMutedSwatch = builderFrom.generate().getDarkMutedSwatch();
                    if (darkMutedSwatch != null) {
                        int rgb = darkMutedSwatch.getRgb();
                        float[] fArr = new float[3];
                        ColorUtils.RGBtoHSB(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
                        float f = C01M3.LIZIZ;
                        float f2 = C01M3.LIZJ;
                        float f3 = C01M3.LIZLLL;
                        if (fArr[1] > f) {
                            fArr[1] = f;
                        }
                        float f4 = fArr[2];
                        if (f4 > f3) {
                            fArr[2] = f3;
                        } else if (f4 <= f2 && f2 != 0.0f) {
                            fArr[2] = f2;
                        }
                        Integer numValueOf2 = Integer.valueOf(ColorUtils.HSBtoRGB(fArr[0], fArr[1], fArr[2]));
                        if (numValueOf2 != null) {
                            numValueOf2.intValue();
                            CoroutinesUtilsKt.LIZIZ(new ALambdaS177S0101000_33(container, numValueOf2.intValue(), 0));
                            if (str != null) {
                                this.LIZ.put(str, numValueOf2);
                            }
                            LRULinkedHashMap<Integer, Integer> lRULinkedHashMap2 = this.LIZIZ;
                            View viewT42 = container.T4();
                            if (viewT42 != null) {
                                iHashCode = viewT42.hashCode();
                            }
                            lRULinkedHashMap2.put(Integer.valueOf(iHashCode), numValueOf2);
                            return true;
                        }
                    }
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688020tv3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1687990tv0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688290tvU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688280tvT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688270tvS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688090tvA();
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688050tv6();
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1688050tv6() { // from class: X.0tv7
            @Override // X.C1688000tv1, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILIIL());
                mutableList.add(new C1688260tvR());
                mutableList.add(new AbstractC2204171B8i() { // from class: X.0Lkn
                    @Override // X.AbstractC2204171B8i
                    public final void onCardViewCreated(View itemView) {
                        ViewGroup.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        super.onCardViewCreated(itemView);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fv_);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + UtilityKotlinExtentionsKt.LIZJ(40);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                        }
                    }
                });
                return mutableList;
            }

            @Override // X.C1688050tv6
            public final boolean LJJJJI() {
                return C2384211IEu.LIZIZ.LJIIJ(LJIJ().c.getContext());
            }

            @Override // X.C1688050tv6, X.C1688000tv1, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final /* bridge */ /* synthetic */ InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewGroup) {
                return LJIIZILJ(context, viewGroup);
            }

            @Override // X.C1688050tv6, X.C1688000tv1
            /* renamed from: LJJJ */
            public final InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                LJJJJ();
                return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d2602);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new Point();
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new Point();
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("ml_channel_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new SpringInterpolator(4.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("opip_keva_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("playlet_page_iaa_task_guide", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new PlayletApiHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return PlayletDataService.LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1693610u44();
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return PlayletDataService.LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C1664560tJD.LIZ.LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C1664560tJD.LIZ.LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new MediaMetadataCompat.Builder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1653580t1V();
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1653700t1h();
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new FeedPlayerModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        PlayletDetailApi.Companion companion = PlayletDetailApi.Companion.LIZ;
        return PlayletDetailApi.Companion.LIZIZ(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Keva.getRepo("series_collect_guide_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1701170uGG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1701150uGE();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1696280u8N(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1696280u8N(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1696280u8N(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new ViewModelStoreOwnerDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C09B3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C09B3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new VideoSurfaceOptPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC20106713f4() { // from class: X.0to8
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "MomentFeedControlComponent";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return C1683800toF.LIZIZ(aweme);
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                boolean z;
                InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
                if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(aweme)) {
                    z = true;
                } else {
                    z = false;
                }
                return !z;
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC20107713fE() { // from class: X.0to7
            @Override // X.InterfaceC20107713fE
            public final int priority() {
                return 0;
            }

            @Override // X.InterfaceC20107713fE
            public final void LJIILJJIL(Aweme aweme, InterfaceC1685040tqF dPlayerData) {
                Intrinsics.checkNotNullParameter(dPlayerData, "dPlayerData");
            }

            @Override // X.InterfaceC20107713fE
            public final void LJIJJ(Aweme aweme, InterfaceC1685040tqF dPlayerData) {
                Intrinsics.checkNotNullParameter(dPlayerData, "dPlayerData");
                if (C1683800toF.LIZIZ(aweme)) {
                    dPlayerData.setMute(true);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterfaceC1659850tBc() { // from class: X.0tZ2
            @Override // X.InterfaceC1659850tBc
            public final boolean LIZ(String eventName, Aweme aweme, InterfaceC20128713ic provider) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(provider, "provider");
                if (Intrinsics.areEqual("aweme_stats", eventName)) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new OnLongPressInterceptListener() { // from class: X.0tRP
            @Override // com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener
            public final boolean onLongPressIntercept(float f, float f2) {
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1679360th5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(C19591011e5.LIZLLL(AppContextManager.INSTANCE.getApplicationContext()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        float f;
        if (!NativeButtonChangeColorExp.LIZ()) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        float f;
        if (!NativeButtonChangeColorExp.LIZ()) {
            f = 0.0f;
        } else {
            f = 0.75f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(C1349370l6q.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_payment_adapter_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("lvideo_preview_tag_experiment", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ml_click_prerender_super_resolution", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("vip_auto_buy", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return HostProxy.getHostService().getHostContext().getDeviceId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feed_touch_event_switch", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("story_waterfall_resume_check_aid", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return SettingsManager.getInstance().getStringValue("story_waterfall_detail_enter_from", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(VideoSurfaceHolderImpl.LJIILIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feed_extend_business_list_setting", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return SmartServiceManager.Companion.instance().getService("smart_multi_task_client_feeds");
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "lpp_play_control");
        cleanModeCommand.LJFF = true;
        return cleanModeCommand;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new CleanModeCommand(false, "lpp_play_control");
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("hunter_video_cover_hide", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6393B44"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(MultiDeviceResumeExperiment.LIZ(false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(MultiDeviceResumeExperiment.LIZJ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ALog.e("MDRPostman", "filterCouldResume: failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        final MultiDeviceResumeLongConnClient multiDeviceResumeLongConnClient = new MultiDeviceResumeLongConnClient();
        multiDeviceResumeLongConnClient.LIZIZ = new WsDataReceiveListener(multiDeviceResumeLongConnClient) { // from class: com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman$longConnManager$2$1$1

            @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman$longConnManager$2$1$1$3", f = "MultiDeviceResumePostman.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman$longConnManager$2$1$1$3, reason: invalid class name */
            public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ C1679450thE $data;
                public final /* synthetic */ String $dataPoint;
                public final /* synthetic */ InterfaceC1679430thC $receiver;
                public final /* synthetic */ C1679460thF $simpleItemInfo;
                public /* synthetic */ Object L$0;
                public Object L$1;
                public Object L$2;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(C1679460thF c1679460thF, C1679450thE c1679450thE, InterfaceC1679430thC interfaceC1679430thC, String str, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.$simpleItemInfo = c1679460thF;
                    this.$data = c1679450thE;
                    this.$receiver = interfaceC1679430thC;
                    this.$dataPoint = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$simpleItemInfo, this.$data, this.$receiver, this.$dataPoint, continuation);
                    anonymousClass3.L$0 = obj;
                    return anonymousClass3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x00a2  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r28) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 354
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman$longConnManager$2$1$1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder r24) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 536
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman$longConnManager$2$1$1.onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder):void");
            }
        };
        return multiDeviceResumeLongConnClient;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(LongerVideoProxyService.landscapeService().LJIILIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(LongerVideoProxyService.landscapeService().LJIILIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Long.valueOf(FeedScrollWidgetOpt.LIZJ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Float.valueOf(FeedScrollWidgetOpt.LIZJ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(FeedScrollWidgetOpt.LIZJ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return FeedScrollWidgetOpt.LIZJ().LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(FeedScrollWidgetOpt.LIZJ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(FeedScrollWidgetOpt.LIZJ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(FeedScrollWidgetOpt.LIZJ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(FeedScrollWidgetOpt.LIZJ().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(FeedScrollWidgetOpt.LIZJ().LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(FeedScrollWidgetOpt.LIZJ().LJIIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(FeedScrollWidgetOpt.LIZJ().LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return FeedScrollWidgetOpt.LIZJ().LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        QLiveData qLiveData = new QLiveData();
        qLiveData.setValue(Boolean.FALSE);
        return qLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        if (Build.VERSION.SDK_INT >= 31) {
            return null;
        }
        return new C2293851Ejk();
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new ScrollDetector("MFScrollGestureMobComponent", null, true, 18);
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (IInnerLiveFloatWindowService) com.bytedance.android.live.utility.ServiceManager.getService(IInnerLiveFloatWindowService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(new AbstractC1681100tjt() { // from class: X.0tjv
        });
        return mutableLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return LongerVideoProxyService.landscapeService().LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        OIPiPService.LIZ.getClass();
        return C1683240tnL.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        OIPiPService.LIZ.getClass();
        return C1683240tnL.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        OIPiPService.LIZ.getClass();
        return C1683240tnL.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        OIPiPService.LIZ.getClass();
        return C1683240tnL.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(C23573095k.LIZLLL(72));
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mvchannel_limited_count_should_show_window", 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mvchannel_limited_day_should_show_window", 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(!C2384211IEu.LIZIZ.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(!C2384211IEu.LIZIZ.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(!C2384211IEu.LIZIZ.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(!C2384211IEu.LIZIZ.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("homepage_mediumvideo_card_ui_opt_v2", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mlvideo_channel_inner_page_rebuild_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ml_in_channel_play_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return ALog.createInstance("photos", AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("homepage_mediumvideo_opt_preload_view_holder", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return AFLambdaS391S0000000_33.get$arr$(199);
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ml_channel_small_card_share_player", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ViewConfiguration.getLongPressTimeout());
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("use_new_bottom_action_delegate", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("ads_payment_btn_status_change", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("iaa_no_preview_show_product_detail_time", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_auto_unlock_in_feed_next", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_auto_unlock_in_feed_next_with_smart", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_iap_preload_personal_strategy", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("iap_no_preview_show_product_detail_time", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("feed_playlet_custom_all_params_setting", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("feed_playlet_custom_params_setting", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("after_playlet_reget_jump_inner", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return SettingsManager.getInstance().getStringValue("series_vip_use_har", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return ALog.createInstance("ad_alog", AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("payment_cdn_expired_check_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("payment_page_pull_up_repeatedly_setting", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("payment_repurchase_refresh_all_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("playlet_null_play_addr_check_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_playlet_reward_auto_unlock_in_inner_feed", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_auth_from_paid_im_channel", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("vip_video_delete_open", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1695780u7Z) IAPBillPagePreCacheConfig.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1695780u7Z) IAPBillPagePreCacheConfig.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (IEntertainmentDebugUIService) ServiceManager.get().getService(IEntertainmentDebugUIService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C1664560tJD.LIZ.LJIILLIIL();
        ALog.d("MediaSessionController", "onPause");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C1664560tJD.LIZ.LJIIZILJ();
        ALog.d("MediaSessionController", "onPlay");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("pinch_background_seekbar_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("pinch_remove_view_npe_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feed_pip_keva_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        PhotosScaleService.INSTANCE.LJIILJJIL().LJIIIIZZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        PhotosScaleService.INSTANCE.LJIILJJIL().LJIIIIZZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return HostProxy.getHostService().getUserService().getCurUserId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (IEntertainmentDebugUIService) ServiceManager.get().getService(IEntertainmentDebugUIService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (IEntertainmentDebugUIService) ServiceManager.get().getService(IEntertainmentDebugUIService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "tryPreRequest end requestData");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("playlet_fold_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ent_show_series_vip_library_entry", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_series_next_insert_recommend", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("playlet_scale_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("playlet_page_schedule_time_out", 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("awe_playlet_watermark_show", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("playlet_play_method_config", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("playlet_enter_related_tag_error", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("playlet_inner_feed_two_refresh", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("playlet_inner_right_bottom_recommend_config", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("moment_tab_offline_hint_limit_count", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return ABManager.getInstance().getStringValue(true, "cast_enter_inner", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_shoot_position_new_icon", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return ALog.createInstance("familiar_alog", AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("need_check_ak", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_reuse_sim_video", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        SoftAdVideoContinuePlayConfig softAdVideoContinuePlayConfig = SoftAdVideoContinuePlayExp.LIZ;
        SoftAdVideoContinuePlayConfig softAdVideoContinuePlayConfig2 = (SoftAdVideoContinuePlayConfig) aBManager.getValueSafely(true, "ad_soft_enable_continue_play_v2", 31744, SoftAdVideoContinuePlayConfig.class, softAdVideoContinuePlayConfig);
        if (softAdVideoContinuePlayConfig2 == null) {
            SoftAdVideoContinuePlayConfig softAdVideoContinuePlayConfig3 = SoftAdVideoContinuePlayExp.LIZ;
            return softAdVideoContinuePlayConfig;
        }
        return softAdVideoContinuePlayConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdPageObserverService.class, false);
        if (serviceFromMap != null) {
            return (IFeedAdPageObserverService) serviceFromMap;
        }
        return FeedAdPageObserverImpl.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_ad_native_button_show", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pty_task_component_select_change", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        float f;
        if (!NativeButtonChangeColorExp.LIZ()) {
            f = 0.75f;
        } else {
            f = 0.15f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        float f;
        if (!NativeButtonChangeColorExp.LIZ()) {
            f = 0.15f;
        } else {
            f = 0.9f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(((Keva) DesktopFloatIconHelper.LIZIZ.getValue()).getBoolean("init_status_reported", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        float f;
        if (!NativeButtonChangeColorExp.LIZ()) {
            f = 1.0f;
        } else {
            f = 0.4f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        float f;
        if (!NativeButtonChangeColorExp.LIZ()) {
            f = 0.9f;
        } else {
            f = 0.15f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "portrait_support_timing_close", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1693380u3h c1693380u3h = ContinuePlayConditionOptConfigExp.LIZ;
        C1693380u3h c1693380u3h2 = (C1693380u3h) aBManager.getValueSafely(true, "continue_play_condition_opt_config", 31744, C1693380u3h.class, c1693380u3h);
        if (c1693380u3h2 == null) {
            C1693380u3h c1693380u3h3 = ContinuePlayConditionOptConfigExp.LIZ;
            return c1693380u3h;
        }
        return c1693380u3h2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C526090KdQ c526090KdQ = ContinuePlayDiskCacheExp.LIZ;
        C526090KdQ c526090KdQ2 = (C526090KdQ) aBManager.getValueSafely(true, "revisit_play_progress_local_record_config", 31744, C526090KdQ.class, c526090KdQ);
        if (c526090KdQ2 == null) {
            C526090KdQ c526090KdQ3 = ContinuePlayDiskCacheExp.LIZ;
            return c526090KdQ;
        }
        return c526090KdQ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "disable_first_video_continue", 31744, 0);
        Lazy lazy = ContinuePlayFirstVideoOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(((Keva) DesktopFloatIconHelper.LIZIZ.getValue()).getBoolean("last_overlay_permission", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = FeedLongPressHapticConfigAb.LIZ;
        C2048207tV c2048207tV = (C2048207tV) aBManager.getValueSafely(true, "feed_long_press_haptic_config", 31744, C2048207tV.class, null);
        if (c2048207tV == null) {
            Lazy lazy2 = FeedLongPressHapticConfigAb.LIZ;
            return null;
        }
        return c2048207tV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "long_press_render_start_status_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "edge_fast_speed_toast_style", 31744, 0);
        Lazy lazy = LongPressFastSpeedToastStyle.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pinch_long_press_hot_area_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pinch_long_press_hot_area_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C1654390t2o c1654390t2o = (C1654390t2o) ABManager.getInstance().getValueSafely(true, "feed_module_init_delay_exp", 31744, C1654390t2o.class, FeedModuleInitDelayExp.LIZ);
        if (c1654390t2o == null) {
            return new C1654390t2o(false, 1, 2);
        }
        return c1654390t2o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "JxPadPinchComponent");
        cleanModeCommand.LJFF = false;
        cleanModeCommand.LJIIIIZZ.add(Integer.valueOf(R.id.igb));
        return cleanModeCommand;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_anchor_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_album_detail_autoplay", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_album_detail_silence", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_album_detail_silence", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_photos_resume_loop", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fix_error_from_group_id", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_error_from_group_id", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fix_error_from_group_id", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ad_insert_rollback", 31744, 1) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ad_insert_int", 31744, 1) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mob_error_report_async", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("ent_from_group_id_opt_enable", 1);
        Lazy lazy = EntFromGroupIdOptEnable.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (!FeedPaymentIAASlideModeExp.LIZIZ().LIZJ() && !FeedPaymentIAASlideModeExp.LIZIZ().LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEFixPhotosFeedPinchPivot", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1693010u36 c1693010u36 = FeedPaymentIAASlideModeExp.LIZ;
        C1693010u36 c1693010u362 = (C1693010u36) aBManager.getValueSafely(true, "iaa_slide_mode", 31744, C1693010u36.class, c1693010u36);
        if (c1693010u362 == null) {
            C1693010u36 c1693010u363 = FeedPaymentIAASlideModeExp.LIZ;
            return c1693010u36;
        }
        return c1693010u362;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("enable_lvideo_pay", 1);
        Lazy lazy = LVideoPaySetting.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pay_video_purchase_jump_common_inner", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("payment_check_right_status_enable", 1);
        Lazy lazy = PaymentCheckRightStatusEnable.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1692840u2p) ABManager.getInstance().getValueSafely(true, "payment_video_refresh_optimize", 31744, C1692840u2p.class, PaymentVideoRefreshOptimize.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1692850u2q) ABManager.getInstance().getValueSafely(true, "payment_video_refresh_optimize_II", 31744, C1692850u2q.class, PaymentVideoRefreshOptimizeII.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "series_common_btn_enable", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_cdn_expired_soon_time_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_playlet_cover_size_43", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        FlowPageBackGestureConfig.EnableCondition[] enableConditionArr = FlowPageBackGestureConfig.LIZ;
        FlowPageBackGestureConfig.EnableCondition[] enableConditionArr2 = (FlowPageBackGestureConfig.EnableCondition[]) aBManager.getValueSafely(true, "flow_page_back_gesture_config", 31744, FlowPageBackGestureConfig.EnableCondition[].class, enableConditionArr);
        if (enableConditionArr2 != null && enableConditionArr2.length != 0) {
            return enableConditionArr2;
        }
        FlowPageBackGestureConfig.EnableCondition[] enableConditionArr3 = FlowPageBackGestureConfig.LIZ;
        return enableConditionArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (PlayletFeedInsertAdExp.LIZIZ().LIZJ() > PlayletFeedInsertAdExp.LIZIZ().LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1697660uAb c1697660uAb = PlayletFeedInsertAdExp.LIZ;
        C1697660uAb c1697660uAb2 = (C1697660uAb) aBManager.getValueSafely(true, "playlet_feed_insert_ad", 31744, C1697660uAb.class, c1697660uAb);
        if (c1697660uAb2 != null) {
            return c1697660uAb2;
        }
        return c1697660uAb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1692420u29 c1692420u29 = PlayletInnerFpsOptExperiment.LIZ;
        C1692420u29 c1692420u292 = (C1692420u29) aBManager.getValueSafely(true, "playlet_inner_fps_opt_exp", 31744, C1692420u29.class, c1692420u29);
        if (c1692420u292 != null) {
            return c1692420u292;
        }
        return c1692420u29;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1697790uAo c1697790uAo = PlayletInsertAdPreloadExp.LIZ;
        C1697790uAo c1697790uAo2 = (C1697790uAo) aBManager.getValueSafely(true, "playlet_insert_ad_preload", 31744, C1697790uAo.class, c1697790uAo);
        if (c1697790uAo2 == null) {
            C1697790uAo c1697790uAo3 = PlayletInsertAdPreloadExp.LIZ;
            return c1697790uAo;
        }
        return c1697790uAo2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1695750u7W c1695750u7W = PlayletPerfDegradeExp.LIZ;
        C1695750u7W c1695750u7W2 = (C1695750u7W) aBManager.getValueSafely(true, "playlet_per_opt_degrade_config", 31744, C1695750u7W.class, c1695750u7W);
        if (c1695750u7W2 != null) {
            return c1695750u7W2;
        }
        return c1695750u7W;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1695960u7r c1695960u7r = PlayletPerfExp.LIZ;
        C1695960u7r c1695960u7r2 = (C1695960u7r) aBManager.getValueSafely(true, "playlet_per_opt_config", 31744, C1695960u7r.class, c1695960u7r);
        if (c1695960u7r2 != null) {
            return c1695960u7r2;
        }
        return c1695960u7r;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1680060tiD c1680060tiD = PlayletPlayFailedRefreshSettings.LIZ;
        C1680060tiD c1680060tiD2 = (C1680060tiD) aBManager.getValueSafely(true, "playlet_play_failed_refresh_settings", 31744, C1680060tiD.class, c1680060tiD);
        if (c1680060tiD2 == null) {
            C1680060tiD c1680060tiD3 = PlayletPlayFailedRefreshSettings.LIZ;
            return c1680060tiD;
        }
        return c1680060tiD2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PlayletSchemaKeyConfig[] playletSchemaKeyConfigArr = PlayletSchemaKeyWhitelistSetting.LIZ;
        PlayletSchemaKeyConfig[] playletSchemaKeyConfigArr2 = (PlayletSchemaKeyConfig[]) settingsManager.getValueSafely("playlet_schema_key_white_list_config", PlayletSchemaKeyConfig[].class, playletSchemaKeyConfigArr);
        if (playletSchemaKeyConfigArr2 == null) {
            PlayletSchemaKeyConfig[] playletSchemaKeyConfigArr3 = PlayletSchemaKeyWhitelistSetting.LIZ;
            return playletSchemaKeyConfigArr;
        }
        return playletSchemaKeyConfigArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "AWENoteDemoteToAlbum", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "from_post_rollback", 31744, 1) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (((Number) RevenueVipVideoWeakenJoinTagExp.LIZ.getValue()).intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "revenue_vip_video_join_guide_tag", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "star_atlas_dou_plus_bottom_bar_unbind", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "publish_chapter_bar_up_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_collect_by_long_press", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_resize_long_image_setting", 2048));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (((Number) CompilationScaleVideoExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (((Number) CompilationScaleVideoExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "compilation_scale_video_by_panel", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dismiss_bad_chapter_bar_with_new_strategy_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean booleanValue = true;
        if (C2319031FjG.LJ()) {
            Lazy lazy = FeedPlayEventOnDemandExp.LIZ;
        } else {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "feed_play_event_on_demand", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1672910tWg c1672910tWg = FeedSelectLiveDataOptAB.LIZ;
        C1672910tWg c1672910tWg2 = (C1672910tWg) aBManager.getValueSafely(true, "select_live_data_opt_v2", 31744, C1672910tWg.class, c1672910tWg);
        if (c1672910tWg2 == null) {
            C1672910tWg c1672910tWg3 = FeedSelectLiveDataOptAB.LIZ;
            return c1672910tWg;
        }
        return c1672910tWg2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C408270Fss c408270Fss = (C408270Fss) ABManager.getInstance().getValueSafely(true, "follow_tab_pin_top_exp", 31744, C408270Fss.class, FollowFeedTabPinTopExp.LIZIZ);
        if (c408270Fss == null) {
            return new C408270Fss(0, 60L);
        }
        return c408270Fss;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "full_scene_play_speed_inherit_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "full_scene_play_speed_inherit_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "homepage_c2_feed_anim_opt", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1679580thR c1679580thR = LLMRecommendFeedbackCardExp.LIZ;
        C1679580thR c1679580thR2 = (C1679580thR) aBManager.getValueSafely(true, "llm_recommend_feedback_card", 31744, C1679580thR.class, c1679580thR);
        if (c1679580thR2 == null) {
            C1679580thR c1679580thR3 = LLMRecommendFeedbackCardExp.LIZ;
            return c1679580thR;
        }
        return c1679580thR2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_llm_large_font_adapt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = SlidesDragEnablePageConfig.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "slides_drag_enable_page_config", 31744, strArr);
        if (strArr2 != null && strArr2.length != 0) {
            return strArr2;
        }
        String[] strArr3 = SlidesDragEnablePageConfig.LIZ;
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        if (C1IIL.LJ()) {
            return 1;
        }
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lego_inflate_lock_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "multi_pool_recycle_when_destroy", 31744, 0);
        Lazy lazy = MultiPoolRecycleWhenDestroyOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1671890tV2 c1671890tV2 = PlaySpeedInheritExperienceOpt.LIZ;
        C1671890tV2 c1671890tV22 = (C1671890tV2) aBManager.getValueSafely(true, "play_speed_inherit_experience_opt", 31744, C1671890tV2.class, c1671890tV2);
        if (c1671890tV22 != null) {
            return c1671890tV22;
        }
        return c1671890tV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C1654370t2m c1654370t2m = (C1654370t2m) ABManager.getInstance().getValueSafely(true, "quick_flow_framework_opt", 31744, C1654370t2m.class, QuickFrameworkOptAB.LIZ);
        if (c1654370t2m == null) {
            return new C1654370t2m();
        }
        return c1654370t2m;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "optimize_seek_bar_alpha", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "slides_drag_exit_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "seekbar_drag_hide_bottom_tab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "seek_bar_hot_zone_check_opt", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("seek_bar_reset_drag", 1);
        Lazy lazy = SeekBarResetDragSettings.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1681870tl8 c1681870tl8 = SeekBarUiLighterAB.LIZ;
        C1681870tl8 c1681870tl82 = (C1681870tl8) aBManager.getValueSafely(true, "seekbar_ui_opt", 31744, C1681870tl8.class, c1681870tl8);
        if (c1681870tl82 == null) {
            C1681870tl8 c1681870tl83 = SeekBarUiLighterAB.LIZ;
            return c1681870tl8;
        }
        return c1681870tl82;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_progress_smaller_when_drag", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vvh_bind_monitor", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "video_sim_seek_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "surface_view_companion_scroller_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "view_pager_listener_crash", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "slides_drag_pad_anim_fix_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1673870tYE c1673870tYE = ViewPagerPrefetchOptAB.LIZ;
        C1673870tYE c1673870tYE2 = (C1673870tYE) aBManager.getValueSafely(true, "view_pager_prefetch_opt", 31744, C1673870tYE.class, c1673870tYE);
        if (c1673870tYE2 == null) {
            C1673870tYE c1673870tYE3 = ViewPagerPrefetchOptAB.LIZ;
            return c1673870tYE;
        }
        return c1673870tYE2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1655420t4T) SettingsManager.getInstance().getValueSafely("pinch_podcast_toast", C1655420t4T.class, PinchPodcastToastSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "story_2.0_lynx_use_cache_pool", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "chapter_and_cooperator_pad_compat_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "adapter_type_config_preload", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bullet_holder_card_fps_watch_time", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "show_video_activity_bullet_card", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_card_frequency_control_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (AlienCardTemplateRealTimeApi.API) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(AlienCardTemplateRealTimeApi.API.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1676870td4 c1676870td4 = AlienCardComponentLoadOptimize.LIZ;
        C1676870td4 c1676870td42 = (C1676870td4) aBManager.getValueSafely(true, "feed_card_template_component_load_opt", 31744, C1676870td4.class, c1676870td4);
        if (c1676870td42 != null) {
            return c1676870td42;
        }
        return c1676870td4;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "special_card_large_font_adapt", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        AlienCardLargeFontAdaptionBlackList.UNDEFINE undefine = AlienCardLargeFontAdaptionBlackList.LIZ;
        ArrayList arrayList = (ArrayList) settingsManager.getValueSafely("special_card_large_font_adapt_black_list", ArrayList.class, undefine);
        if (arrayList != null) {
            return arrayList;
        }
        return undefine;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "alien_card_leak_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_card_bytelink_enter_foreground_subscribe", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_card_bytelink_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1674110tYc c1674110tYc = AlienCardTrackAddParamConfig.LIZ;
        C1674110tYc c1674110tYc2 = (C1674110tYc) aBManager.getValueSafely(true, "ec_lynx_card_issue_track_config_new", 31744, C1674110tYc.class, c1674110tYc);
        if (c1674110tYc2 != null) {
            return c1674110tYc2;
        }
        return c1674110tYc;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_bottom_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "long_related_item_common_bar", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "medium_related_item_common_bar", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_insert_index_ab", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABConfig.LIZ.getClass();
        if (ABConfig.LIZLLL()) {
            return new CacheLoaderV2();
        }
        return new InterfaceC20188313sE() { // from class: X.13WU
            @Override // X.InterfaceC20188313sE
            public final void LIZ() {
            }

            @Override // X.InterfaceC20188313sE
            public final void LIZJ(int i) {
            }

            @Override // X.InterfaceC20188313sE
            public final void LIZLLL(boolean z) {
            }

            @Override // X.InterfaceC20188313sE
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC20188313sE
            public final void LJFF(boolean z, boolean z2) {
            }

            @Override // X.InterfaceC20188313sE
            public final boolean LJI() {
                return true;
            }

            @Override // X.InterfaceC20188313sE
            public final int LJII() {
                return 0;
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIIIZ(boolean z) {
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIIJ(int i) {
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIIJJI() {
            }

            @Override // X.InterfaceC20188313sE
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIILIIL() {
            }

            @Override // X.InterfaceC20188313sE
            public final int LJIILJJIL() {
                return -1;
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIILLIIL() {
            }

            @Override // X.InterfaceC20188313sE
            public final long LJIJ() {
                return -1L;
            }

            @Override // X.InterfaceC20188313sE
            public final int LJIJI() {
                return 0;
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIJJ() {
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIJJLI(boolean z) {
            }

            @Override // X.InterfaceC20188313sE
            public final boolean LJIL(String str) {
                return false;
            }

            @Override // X.InterfaceC20188313sE
            public final void LJJ() {
            }

            @Override // X.InterfaceC20188313sE
            public final void LJJI() {
            }

            @Override // X.InterfaceC20188313sE
            public final boolean LJJIFFI() {
                return false;
            }

            @Override // X.InterfaceC20188313sE
            public final boolean LJJII() {
                return false;
            }

            @Override // X.InterfaceC20188313sE
            public final void LJJIII() {
            }

            @Override // X.InterfaceC20188313sE
            public final void LJJIIJ(int i, Aweme aweme) {
            }

            @Override // X.InterfaceC20188313sE
            public final void LJJIIJZLJL(String str, String str2) {
            }

            @Override // X.InterfaceC20188313sE
            public final long getCacheSize() {
                return 0L;
            }

            @Override // X.InterfaceC20188313sE
            public final String getUpdateTime() {
                return "";
            }

            @Override // X.InterfaceC20188313sE
            public final void init() {
            }

            @Override // X.InterfaceC20188313sE
            public final void onRenderFirstFrame() {
            }

            @Override // X.InterfaceC20188313sE
            public final InterfaceC19892912lg LJJIIZ() {
                return new C19873712ia();
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIILL(FragmentActivity lifecycleOwner, InterfaceC20188013sB offlineModeCacheListener) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(offlineModeCacheListener, "offlineModeCacheListener");
            }

            @Override // X.InterfaceC20188313sE
            public final void LJIIZILJ(LifecycleOwner lifecycleOwner, C20191913so houseOpenListener) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(houseOpenListener, "houseOpenListener");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "feed_consistency_check_recover", 31744, 1);
        Lazy lazy = FeedConsistencyCheckRecoverExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "feed_consistency_check_unselected", 31744, 0);
        Lazy lazy = FeedConsistencyCheckUnselectedExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_play_listener_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_ui_play_listener_leak", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "photo_fix_long_press_touch", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "av_feed_share_co_play_speed_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "aweme_copy_bottom_bar_opt", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "compilation_play_observer_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "double_click_touch_event_send", 31744, 0);
        Lazy lazy = DoubleClickTouchEventSendExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "player_release_callback_leak_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1672490tW0 c1672490tW0 = FeedVideoBottomChapterSettings.LIZ;
        C1672490tW0 c1672490tW02 = (C1672490tW0) settingsManager.getValueSafely("feed_bottom_chapter_seekbar_config", C1672490tW0.class, c1672490tW0);
        if (c1672490tW02 == null) {
            C1672490tW0 c1672490tW03 = FeedVideoBottomChapterSettings.LIZ;
            return c1672490tW0;
        }
        return c1672490tW02;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "first_video_use_jpeg", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("slides_photo_resize_ratio", 0.5625f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_load_more_scroll_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "follow_up_playback_sequence", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "follow_up_playback_sequence_switch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "global_popup_intercept_start_play", 31744, 1);
        Lazy lazy = GlobalPopupInterceptStartPlayExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "payment_dash_no_encrypt_prepare", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "payment_mp4_no_encrypt_prepare_disable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "snapshot_bitmap_memory", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_tryPlay_when_page_destroy", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_reuse_cover_from_2c", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "widget_container_invalidate_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Long.valueOf((long) (ABManager.getInstance().getFloatValue(true, "slides_interval_time", 31744, 1.8f) * 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (((C1678420tfZ) WidgetContainerLogTrace.LIZIZ.getValue()).LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1678420tfZ c1678420tfZ = WidgetContainerLogTrace.LIZ;
        C1678420tfZ c1678420tfZ2 = (C1678420tfZ) aBManager.getValueSafely(true, "widget_container_log_trace", 31744, C1678420tfZ.class, c1678420tfZ);
        if (c1678420tfZ2 == null) {
            C1678420tfZ c1678420tfZ3 = WidgetContainerLogTrace.LIZ;
            return c1678420tfZ;
        }
        return c1678420tfZ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_main_module_large_font_adaptation", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_title_large_font_adaption", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "long_press_panel_launch_opt", 31744, 0);
        Lazy lazy = LongPressPanelLaunchOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "long_press_modal_show_hint_label", 31744, 1);
        Lazy lazy = LongPressPlayControlModalBottomTipsExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "long_press_play_control_modal_fast_speed", 31744, 1);
        Lazy lazy = LongPressPlayControlModalFastSpeedExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1672580tW9(R.drawable.__res_0x7f08139c, R.drawable.__res_0x7f08139c, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"), -1, ViewCompat.MEASURED_STATE_MASK, "不感兴趣");
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1672580tW9(R.drawable.__res_0x7f082e9a, R.drawable.__res_0x7f082e9a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"), -1, "转发");
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = LongPressPlayControlModalItemsExp.LIZ;
        return (String[]) aBManager.getValueSafely(true, "long_press_play_control_modal_quick_items", 31744, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "long_press_play_control_max_scroll_threshold", 31744, 80));
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "long_press_play_control_min_scroll_threshold", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "lpp");
        cleanModeCommand.LJFF = false;
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZLLL();
        return cleanModeCommand;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(false, "lpp");
        cleanModeCommand.LJFF = false;
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZLLL();
        return cleanModeCommand;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1674780tZh c1674780tZh = LongPressPanelSpeedOptimize.LIZIZ;
        C1674780tZh c1674780tZh2 = (C1674780tZh) aBManager.getValueSafely(true, "long_press_panel_speed_optimize", 31744, C1674780tZh.class, c1674780tZh);
        if (c1674780tZh2 == null) {
            Float[] fArr = LongPressPanelSpeedOptimize.LIZ;
            return c1674780tZh;
        }
        return c1674780tZh2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_mask_hide_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (MultiDeviceResumeExperiment.LIZJ().LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "image_beat_photo_max_duration", 31744, 1800));
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (MultiDeviceResumeHttpClient.MRDApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(MultiDeviceResumeHttpClient.MRDApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        if (MultiDeviceResumeNewManager.LIZJ == ScreenMode.PORTRAIT) {
            MultiDeviceResumePortraitDialog.Companion.getClass();
            C1679520thL.LIZIZ(3, null);
        } else {
            MultiDeviceResumeSearchDialog.Companion.getClass();
            C07GR.LIZ(3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        if (MultiDeviceResumeNewManager.LIZJ == ScreenMode.PORTRAIT) {
            MultiDeviceResumePortraitDialog.Companion.getClass();
            C1679520thL.LIZIZ(3, null);
        } else {
            MultiDeviceResumeSearchDialog.Companion.getClass();
            C07GR.LIZ(3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("dmt_fix_full_video_black_issue", -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "image_beat_photo_min_duration", 31744, 600));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "correct_view_pager_height", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fix_first_video_cannot_pause", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "player_controller_npe_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_player_context_observe_on_demand", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_aweme_speed_sync_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "image_crop_ctrl_text_len", 31744, 60));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "feed_scroll_widget");
        cleanModeCommand.LIZJ();
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LJFF = true;
        cleanModeCommand.LIZLLL = 2147483632;
        return cleanModeCommand;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "clean_mode_observer_crash_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (String) PadCommonServiceImpl.LIZJ().LJJIFFI(get$arr$(322), get$arr$(323));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "questionnaire_31_slides_fix", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Lazy lazy = LandscapeGeneralSearchExperiment.LIZ;
        return Boolean.valueOf(((Boolean) LandscapeGeneralSearchExperiment.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "desc_touch_event_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Lazy lazy = LandscapeGeneralSearchExperiment.LIZ;
        return Boolean.valueOf(((Boolean) LandscapeGeneralSearchExperiment.LIZIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_feed_playback_mode", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_feed_scroll_style", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_video_calc_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "opt_anim_alpha_overlapping_render", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "clean_mode_idle_alpha_check_offset", 31744, 300));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1663310tHC c1663310tHC = PhotoBgColorPerfOpt.LIZ;
        C1663310tHC c1663310tHC2 = (C1663310tHC) aBManager.getValueSafely(true, "AWEPhotoBackgroundColorPerfOpt", 31744, C1663310tHC.class, c1663310tHC);
        if (c1663310tHC2 != null) {
            return c1663310tHC2;
        }
        return c1663310tHC;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1659650tBI c1659650tBI = FeedScrollWidgetOpt.LIZ;
        C1659650tBI c1659650tBI2 = (C1659650tBI) aBManager.getValueSafely(true, "feed_scroll_widget_opt", 31744, C1659650tBI.class, c1659650tBI);
        if (c1659650tBI2 == null) {
            C1659650tBI c1659650tBI3 = FeedScrollWidgetOpt.LIZ;
            return c1659650tBI;
        }
        return c1659650tBI2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (FeedScrollWidgetOpt.LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (FeedScrollWidgetOpt.LIZLLL() != ShowTiming.IDLE_AND_SELECTED && FeedScrollWidgetOpt.LIZLLL() != ShowTiming.FIRST_FRAME_RENDER && FeedScrollWidgetOpt.LIZLLL() != ShowTiming.COMPLETE_SCROLL) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        PhotoFirstLaunchOptAB2.Config config = PhotoFirstLaunchOptAB2.LIZ;
        PhotoFirstLaunchOptAB2.Config config2 = (PhotoFirstLaunchOptAB2.Config) aBManager.getValueSafely(true, "PhotosFirstLaunchOpt2", 31744, PhotoFirstLaunchOptAB2.Config.class, config);
        if (config2 == null) {
            PhotoFirstLaunchOptAB2.Config config3 = PhotoFirstLaunchOptAB2.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (FeedScrollWidgetOpt.LIZJ().LJIIJJI() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "opt_clean_mode_anim", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "opt_regular_alpha_overlapping_render", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "PhotoFirstLaunchReportOpt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_pip_content_view_error", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_pip_content_view_transparent_error", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_pip_disable_inner_guide_dialog", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_pip_disable_long_press_entrance", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (((Number) PIPEnablePhotoExperiment.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (((Number) PIPEnablePhotoExperiment.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        float f = 1.0f;
        float floatValue = SettingsManager.getInstance().getFloatValue("AWEAlbumNewVideoPlayFinishThreshold", 1.0f);
        if (floatValue > 0.0f && floatValue <= 1.0f) {
            f = floatValue;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (((Number) PIPEnablePhotoExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_pip_enable_photo_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_pip_first_frame_render_error", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pad_pip_fix_npe", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_pip_background_guide_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_pip_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "phone_feed_pip_style", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "photos_detail_comment_early_request", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "tab_land_module", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (String) PadCommonServiceImpl.LIZJ().LJJIFFI(get$arr$(386), get$arr$(387));
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "disable_feed_cover_animation_of_first_video", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1663400tHL c1663400tHL = PhotosDetailCropAdjustAB.LIZ;
        C1663400tHL c1663400tHL2 = (C1663400tHL) aBManager.getValueSafely(true, "PhotosDetailCropAdjustAB", 31744, C1663400tHL.class, c1663400tHL);
        if (c1663400tHL2 == null) {
            C1663400tHL c1663400tHL3 = PhotosDetailCropAdjustAB.LIZ;
            return c1663400tHL;
        }
        return c1663400tHL2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_cover_animation_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_cover_enable_when_playing", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creative_sticker_widget_degrade", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creative_sticker_widget_sync_load", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_story_dou_plus_popover_experiment", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_story_long_press_panel_hide_experiment", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        String strLIZ;
        Activity resumedActivity = HostProxy.getHostService().getHostAppService().getResumedActivity();
        if (resumedActivity == null || (strLIZ = HostProxy.getHostService().getHostContext().LIZ(resumedActivity)) == null) {
            return "";
        }
        return strLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        SlidesFeedAlignAndDescConfigHelper.AlignAndDescConfig alignAndDescConfig = SlidesFeedAlignAndDescConfigHelper.LIZ;
        SlidesFeedAlignAndDescConfigHelper.AlignAndDescConfig alignAndDescConfig2 = (SlidesFeedAlignAndDescConfigHelper.AlignAndDescConfig) aBManager.getValueSafely(true, "slides_align_desc_config", 31744, SlidesFeedAlignAndDescConfigHelper.AlignAndDescConfig.class, alignAndDescConfig);
        if (alignAndDescConfig2 == null) {
            SlidesFeedAlignAndDescConfigHelper.AlignAndDescConfig alignAndDescConfig3 = SlidesFeedAlignAndDescConfigHelper.LIZ;
            return alignAndDescConfig;
        }
        return alignAndDescConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_long_click_to_share", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_video_client_show_enable_new", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_client_show_fix_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_client_show_fix_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        int iLIZJ;
        if (C14HE.LJIIJJI() == 0) {
            iLIZJ = C853520XTn.LIZJ();
        } else {
            iLIZJ = 0;
        }
        return Integer.valueOf(iLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterpolatorC836940Wld(0.49f, 0.06f, 0.41f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new InterpolatorC836940Wld(0.72f, 0.33f, 0.24f, 0.93f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1681490tkW c1681490tkW = BottomTabScrollExperiment.LIZ;
        C1681490tkW c1681490tkW2 = (C1681490tkW) aBManager.getValueSafely(true, "bottom_tab_scroll", 31744, C1681490tkW.class, c1681490tkW);
        if (c1681490tkW2 == null) {
            C1681490tkW c1681490tkW3 = BottomTabScrollExperiment.LIZ;
            return c1681490tkW;
        }
        return c1681490tkW2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_album_long_press_seek_bar", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "seek_bar_active_dragging_align", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1681680tkp) ABManager.getInstance().getValueSafely(true, "seek_bar_hot_zone", 31744, C1681680tkp.class, SeekBarHotZoneSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1681350tkI c1681350tkI = SeekBarLongPressAB.LIZ;
        C1681350tkI c1681350tkI2 = (C1681350tkI) aBManager.getValueSafely(true, "long_press_enable_seek_bar", 31744, C1681350tkI.class, c1681350tkI);
        if (c1681350tkI2 != null) {
            return c1681350tkI2;
        }
        return c1681350tkI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "seekbar_long_press_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Long.valueOf(SettingsManager.getInstance().getIntValue("AWEAlbumFinishTujiTrackTimerDuration", 5000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "long_press_enable_seek_bar_pad_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1681540tkb c1681540tkb = SeekBarThumbPreviewMode.LIZ;
        C1681540tkb c1681540tkb2 = (C1681540tkb) aBManager.getValueSafely(true, "progress_frame_selection_mode", 31744, C1681540tkb.class, c1681540tkb);
        if (c1681540tkb2 == null) {
            C1681540tkb c1681540tkb3 = SeekBarThumbPreviewMode.LIZ;
            return c1681540tkb;
        }
        return c1681540tkb2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "seek_bar_thumb_request_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1681500tkX c1681500tkX = SeekBarPreciseAdjustment.LIZ;
        C1681500tkX c1681500tkX2 = (C1681500tkX) aBManager.getValueSafely(true, "progress_fine_adjustment_mode", 31744, C1681500tkX.class, c1681500tkX);
        if (c1681500tkX2 == null) {
            C1681500tkX c1681500tkX3 = SeekBarPreciseAdjustment.LIZ;
            return c1681500tkX;
        }
        return c1681500tkX2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "create_view_holder_cache_report", 31744, 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "dynamic_view_holder_cache_report", 31744, 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1673880tYF c1673880tYF = FeedCacheReportAB.LIZ;
        C1673880tYF c1673880tYF2 = (C1673880tYF) aBManager.getValueSafely(true, "view_holder_cache_report", 31744, C1673880tYF.class, c1673880tYF);
        if (c1673880tYF2 == null) {
            C1673880tYF c1673880tYF3 = FeedCacheReportAB.LIZ;
            return c1673880tYF;
        }
        return c1673880tYF2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "detail_feed_fake_cover_visible_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        SlidesSmartPlayTimePreloadAB.Config config = SlidesSmartPlayTimePreloadAB.LIZ;
        SlidesSmartPlayTimePreloadAB.Config config2 = (SlidesSmartPlayTimePreloadAB.Config) aBManager.getValueSafely(true, "AWESmartPlayTimePreloadAB", 31744, SlidesSmartPlayTimePreloadAB.Config.class, config);
        if (config2 == null) {
            SlidesSmartPlayTimePreloadAB.Config config3 = SlidesSmartPlayTimePreloadAB.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_feed_fake_cover_visible_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "is_enable_to_update_aweme_fe_data", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_hide_tab_from_comment_dislike_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        Map<String, String> map = BlurHashMetaDataSetting.LIZ;
        Map map2 = (Map) aBManager.getValueSafely(true, "image_preview_meta_data", 31744, Map.class, map);
        if (map2 == null) {
            Map<String, String> map3 = BlurHashMetaDataSetting.LIZ;
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        PhotosBlurHashAB.BlurHashConfig blurHashConfig = PhotosBlurHashAB.LIZ;
        PhotosBlurHashAB.BlurHashConfig blurHashConfig2 = (PhotosBlurHashAB.BlurHashConfig) aBManager.getValueSafely(true, "AWEPhotosShowBlurhash", 31744, PhotosBlurHashAB.BlurHashConfig.class, blurHashConfig);
        if (blurHashConfig2 == null) {
            PhotosBlurHashAB.BlurHashConfig blurHashConfig3 = PhotosBlurHashAB.LIZ;
            return blurHashConfig;
        }
        return blurHashConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = ImageBitrateSettings.LIZ;
        ImageBitrate imageBitrate = (ImageBitrate) aBManager.getValueSafely(true, "image_bitrate", 31744, ImageBitrate.class, null);
        if (imageBitrate == null) {
            Lazy lazy2 = ImageBitrateSettings.LIZ;
            return null;
        }
        return imageBitrate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("familiar_rs_memory_threshold", 0.95f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "AWESRAppMemoryThreshold", 31744, 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        SlidesSmartScrollSpeedPreloadAB.Config config = SlidesSmartScrollSpeedPreloadAB.LIZ;
        SlidesSmartScrollSpeedPreloadAB.Config config2 = (SlidesSmartScrollSpeedPreloadAB.Config) aBManager.getValueSafely(true, "AWESmartScrollSpeedPreloadAB", 31744, SlidesSmartScrollSpeedPreloadAB.Config.class, config);
        if (config2 == null) {
            SlidesSmartScrollSpeedPreloadAB.Config config3 = SlidesSmartScrollSpeedPreloadAB.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "AWESRFrescoMemoryThreshold", 31744, 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        PhotosFpsOptConfig photosFpsOptConfig = PhotosFpsOptAB.LIZ;
        PhotosFpsOptConfig photosFpsOptConfig2 = (PhotosFpsOptConfig) aBManager.getValueSafely(true, "PhotosFpsOptAB", 31744, PhotosFpsOptConfig.class, photosFpsOptConfig);
        if (photosFpsOptConfig2 == null) {
            PhotosFpsOptConfig photosFpsOptConfig3 = PhotosFpsOptAB.LIZ;
            return photosFpsOptConfig;
        }
        return photosFpsOptConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        PhotosSharpAB.Config config = PhotosSharpAB.LIZ;
        PhotosSharpAB.Config config2 = (PhotosSharpAB.Config) aBManager.getValueSafely(true, "AWEPhotosSharp", 31744, PhotosSharpAB.Config.class, config);
        if (config2 == null) {
            PhotosSharpAB.Config config3 = PhotosSharpAB.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "photos_sr_launch_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        PreloadConfig preloadConfig = SlidesPreloadConfigExperiment.LIZ;
        PreloadConfig preloadConfig2 = (PreloadConfig) aBManager.getValueSafely(true, "preload_image_config", 31744, PreloadConfig.class, preloadConfig);
        if (preloadConfig2 == null) {
            PreloadConfig preloadConfig3 = SlidesPreloadConfigExperiment.LIZ;
            return preloadConfig;
        }
        return preloadConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        SlidesPreloadConfig slidesPreloadConfig = SlidesPreloadSetting.LIZ;
        SlidesPreloadConfig slidesPreloadConfig2 = (SlidesPreloadConfig) aBManager.getValueSafely(true, "preload_slides_config", 31744, SlidesPreloadConfig.class, slidesPreloadConfig);
        if (slidesPreloadConfig2 == null) {
            SlidesPreloadConfig slidesPreloadConfig3 = SlidesPreloadSetting.LIZ;
            return slidesPreloadConfig;
        }
        return slidesPreloadConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "slides_super_resolution", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "double_dual_enter_detail_anim_use_v2", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1675490taq c1675490taq = IMShareIconFlipExp.LIZ;
        C1675490taq c1675490taq2 = (C1675490taq) aBManager.getValueSafely(true, "im_share_icon_flip_exp", 31744, C1675490taq.class, c1675490taq);
        if (c1675490taq2 != null) {
            return c1675490taq2;
        }
        return c1675490taq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jx_publish_reedit_anchor_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1671930tV6 c1671930tV6 = JXVideoHolderDiffStructSceneSettings.LIZ;
        C1671930tV6 c1671930tV62 = (C1671930tV6) settingsManager.getValueSafely("jx_video_holder_diff_black_config", C1671930tV6.class, c1671930tV6);
        if (c1671930tV62 != null) {
            return c1671930tV62;
        }
        return c1671930tV6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_horizontal_colouring_color_opt_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "landscape_colouring_scene_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "q_livedata_unregister_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "FeedBindDelayDataReportAB", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(!ABManager.getInstance().getBooleanValue(true, "listen_feed_hidden_top_filter", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "live_user_gson_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_cover_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_open_sr", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_video_use_surfaceview", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "seek_bar_memory_leak_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "seekbar_pop_over_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (((C1681750tkw) SeekBarSystemExclusionAb.LIZIZ.getValue()).LJ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1681750tkw c1681750tkw = SeekBarSystemExclusionAb.LIZ;
        C1681750tkw c1681750tkw2 = (C1681750tkw) aBManager.getValueSafely(true, "seek_bar_exclusion_system_config", 31744, C1681750tkw.class, c1681750tkw);
        if (c1681750tkw2 == null) {
            C1681750tkw c1681750tkw3 = SeekBarSystemExclusionAb.LIZ;
            return c1681750tkw;
        }
        return c1681750tkw2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "set_system_gesture_when_vc", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "long_video_endingpoint_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "long_video_auto_play_next_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "long_video_episode_collect_to_album", 31744, 0);
        Lazy lazy = LongVideoCollectLandingExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "long_video_plus_fix_desc", 31744, 1);
        Lazy lazy = LongVideoDescFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = false;
        int intValue = SettingsManager.getInstance().getIntValue("long_video_highlights_bubble", 0);
        Lazy lazy = LongVideoHighlightsBubble.LIZ;
        if (intValue != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "long_video_interaction_element_avoidance", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "long_video_super_resolution_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "long_video_pre_create_start_time_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = false;
        int intValue = SettingsManager.getInstance().getIntValue("long_video_highlight_pop_debug", 0);
        Lazy lazy = LongVideoHighlightPopDebug.LIZ;
        if (intValue != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = false;
        int intValue = SettingsManager.getInstance().getIntValue("long_video_highlight_panel_disable_rebuild", 0);
        Lazy lazy = LongVideoHighlightPanelDisableRebuild.LIZ;
        if (intValue == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1700090uEW c1700090uEW = LongVideoHighlightPanelHeight.LIZ;
        C1700090uEW c1700090uEW2 = (C1700090uEW) settingsManager.getValueSafely("long_video_highlight_panel_height", C1700090uEW.class, c1700090uEW);
        if (c1700090uEW2 == null) {
            C1700090uEW c1700090uEW3 = LongVideoHighlightPanelHeight.LIZ;
            return c1700090uEW;
        }
        return c1700090uEW2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1688920twV c1688920twV = LongVideoAutoPlayNextSetting.LIZ;
        C1688920twV c1688920twV2 = (C1688920twV) settingsManager.getValueSafely("long_video_auto_play_next_config", C1688920twV.class, c1688920twV);
        if (c1688920twV2 != null) {
            return c1688920twV2;
        }
        return c1688920twV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1676110tbq c1676110tbq = FeedDirectPlayGameConfig.LIZ;
        C1676110tbq c1676110tbq2 = (C1676110tbq) settingsManager.getValueSafely("tmg_feed_game_config", C1676110tbq.class, c1676110tbq);
        if (c1676110tbq2 != null) {
            return c1676110tbq2;
        }
        return c1676110tbq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        FeedDirectPlayGameUiConfig feedDirectPlayGameUiConfig = FeedDirectPlayGameUiConfigSettings.LIZ;
        FeedDirectPlayGameUiConfig feedDirectPlayGameUiConfig2 = (FeedDirectPlayGameUiConfig) settingsManager.getValueSafely("tmg_feed_game_ui_config", FeedDirectPlayGameUiConfig.class, feedDirectPlayGameUiConfig);
        if (feedDirectPlayGameUiConfig2 == null) {
            FeedDirectPlayGameUiConfig feedDirectPlayGameUiConfig3 = FeedDirectPlayGameUiConfigSettings.LIZ;
            return feedDirectPlayGameUiConfig;
        }
        return feedDirectPlayGameUiConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "poi_footprint_compilation", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Float.valueOf(HostProxy.getHostService().getHostAppService().getDeviceScore());
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "medium_chan_card_use_mask", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "midvideo_card_danmaku_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1700690uFU c1700690uFU = MLChannelPerfOpt1.LIZ;
        C1700690uFU c1700690uFU2 = (C1700690uFU) aBManager.getValueSafely(true, "ml_channel_perf_1d0", 31744, C1700690uFU.class, c1700690uFU);
        if (c1700690uFU2 != null) {
            return c1700690uFU2;
        }
        return c1700690uFU;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (String) PadCommonServiceImpl.LIZJ().LJJIFFI(get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), get$arr$(515));
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_video_card_digg_enable", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1687280ttr c1687280ttr = CardSectionLocationExp.LIZ;
        C1687280ttr c1687280ttr2 = (C1687280ttr) aBManager.getValueSafely(true, "ml_video_card_resource_location_config", 31744, C1687280ttr.class, c1687280ttr);
        if (c1687280ttr2 == null) {
            C1687280ttr c1687280ttr3 = CardSectionLocationExp.LIZ;
            return c1687280ttr;
        }
        return c1687280ttr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mv_channel_danmaku_threshold", 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "horizontal_inner_flow_load_more_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1654340t2j c1654340t2j = MLDetailPageOptConfigExperiments.LIZ;
        C1654340t2j c1654340t2j2 = (C1654340t2j) aBManager.getValueSafely(true, "detail_page_play_opt", 31744, C1654340t2j.class, c1654340t2j);
        if (c1654340t2j2 == null) {
            C1654340t2j c1654340t2j3 = MLDetailPageOptConfigExperiments.LIZ;
            return c1654340t2j;
        }
        return c1654340t2j2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        Set<String> set = MLVideoBannerTypeSkipFilter.LIZ;
        Set set2 = (Set) aBManager.getValueSafely(true, "ml_video_banner_type_skip_filter", 31744, Set.class, set);
        if (set2 != null) {
            return set2;
        }
        return set;
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ml_video_clip_padding_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ml_channel_playable_card_loading", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1686030trq c1686030trq = PlayableCoverOptSettings.LIZ;
        C1686030trq c1686030trq2 = (C1686030trq) aBManager.getValueSafely(true, "ml_channel_playable_cover_opt", 31744, C1686030trq.class, c1686030trq);
        if (c1686030trq2 == null) {
            C1686030trq c1686030trq3 = PlayableCoverOptSettings.LIZ;
            return c1686030trq;
        }
        return c1686030trq2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ml_channel_new_arch_fix_pause", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_playable_video_cover_animator", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ml_playable_video_use_surface_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1670370tSa c1670370tSa = PhotosChainLogConfig.LIZ;
        C1670370tSa c1670370tSa2 = (C1670370tSa) settingsManager.getValueSafely("AWEPhotosChainLogConfig", C1670370tSa.class, c1670370tSa);
        if (c1670370tSa2 == null) {
            C1670370tSa c1670370tSa3 = PhotosChainLogConfig.LIZ;
            return c1670370tSa;
        }
        return c1670370tSa2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("familiar_clips_load_more_threshold", 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (EpisodeMetaApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(EpisodeMetaApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean booleanValue = true;
        if (!C2319031FjG.LIZLLL()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "seekbar_init_degrade_for_all", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_cover_fade_duration", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "oplayer_gray_alog_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "oplayer_online_alog_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Lazy lazy = DPlayerProgressExperiments.LIZ;
        boolean z = true;
        if (((Number) DPlayerProgressExperiments.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_slides_v2_enabled", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dplayer_progress_callback_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Lazy lazy = DPlayerSetSurfacePlayRequestExp.LIZ;
        boolean z = true;
        if (((Number) DPlayerSetSurfacePlayRequestExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dplayer_set_surface_play_request", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Lazy lazy = DPlayerStopInterceptorExperiments.LIZ;
        boolean z = true;
        if (((Number) DPlayerStopInterceptorExperiments.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "d_player_stop_interceptor_on_pause", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "dplayer_volume_progress", 31744, 100.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        Lazy lazy = MLChannelLargeCardStopOnViewGoneExperiments.LIZ;
        if (((Number) MLChannelLargeCardStopOnViewGoneExperiments.LIZIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_large_card_stop_on_view_gone", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        Lazy lazy = MLChannelVideoPreLoadExperiments.LIZ;
        if (((Number) MLChannelVideoPreLoadExperiments.LIZIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_video_preload_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "slides_progress_bar_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        Lazy lazy = MLChannelVideoSuperResolutionExperiments.LIZ;
        if (((Number) MLChannelVideoSuperResolutionExperiments.LIZIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_video_super_resolution_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "oseekbar_config_calc_floor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("oseekbar_thumb_drawable_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_landscape_intercept_log", 31744, 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        long jLongValue;
        Long longOrNull;
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (deviceId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(deviceId)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        return Long.valueOf(jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean booleanValue = true;
        if (!C1IIL.LJ() && !C1IIL.LJFF()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "get_server_did_opt", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_playlet_iaa_show_task_dialog", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (int[]) ABManager.getInstance().getValueSafely(true, "charge_video_type_delete_open", 31744, int[].class, ChargeVideoTypeDeleteOpenAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_free_watch_disable_dialog", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (String[]) ABManager.getInstance().getValueSafely(true, "ent_bill_schema_key_words", 31744, EntBillSchemaKeyWords.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(HostProxy.getHostService().getHostContext().getAppId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "desc_related_video_stable_entry_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "free_watch_block_card_new_ui_style_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "payment_auto_open_local_paid_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "newer_coupon_card_ui", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "payment_load_data_available", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("feed_payment_multiple_order_refresh", 1);
        Lazy lazy = FeedPaymentMultipleOrderRefresh.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "preview_charge_auto_open_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "related_video_first_video_preload", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("feed_payment_refresh_aweme_settings", 1);
        Lazy lazy = FeedPaymentRefreshAwemeSettings.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_payment_seek_crash", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("feed_payment_viewholder_selected", 1);
        Lazy lazy = FeedPaymentViewHolderSelectedExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_series_vip_ent_bill_card_experiment", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_series_vip_ent_bill_card_experiment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "free_video_charge_mix_delete_open", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("enable_iaa_continue_play_register_fix", 1);
        Lazy lazy = IAAContinuePlayRegisterFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1694250u56) ABManager.getInstance().getValueSafely(true, "iaa_refresh_time_optimize", 31744, C1694250u56.class, IAARefreshTimeOptimize.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "iaa_slide_and_passive_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "iaa_with_standby_paid_way", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "iaa_with_standby_paid_way", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "iaa_with_standby_paid_way_force_auto_unlock_current", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1695780u7Z) ABManager.getInstance().getValueSafely(true, "bill_page_data_pre_caching", 31744, C1695780u7Z.class, IAPBillPagePreCacheConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "iaa_slide_against_insert_ad_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1695540u7B) SettingsManager.getInstance().getValueSafely("longvideo_iaa_config", C1695540u7B.class, LongVideoAdUISetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "l_video_ab_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1694690u5o c1694690u5o = LynxViewPreloadExperiment.LIZ;
        C1694690u5o c1694690u5o2 = (C1694690u5o) aBManager.getValueSafely(true, "lynx_view_preload_experiment", 31744, C1694690u5o.class, c1694690u5o);
        if (c1694690u5o2 != null) {
            return c1694690u5o2;
        }
        return c1694690u5o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "other_payment_ent_bill_card_experiment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "payment_auto_open_pay_page_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("payment_encrypt_mp4_no_ak_play_check_setting", 0) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1693920u4Z) SettingsManager.getInstance().getValueSafely("payment_monitor_strategy_setting", C1693920u4Z.class, PaymentMonitorStrategySetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("feed_payment_play_enable", 1);
        Lazy lazy = PaymentPlayMonitorEnable.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("feed_payment_play_stack_trace_enable", 1);
        Lazy lazy = PaymentPlayMonitorStackTraceSetting.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (PaymentRePurchaseExperiment.LIZIZ() != 1 && PaymentRePurchaseExperiment.LIZIZ() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "payment_series_repurchase_experiment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1693000u35 c1693000u35 = PlayletIAAPreloadExp.LIZ;
        C1693000u35 c1693000u352 = (C1693000u35) aBManager.getValueSafely(true, "playlet_iaa_preload_config", 31744, C1693000u35.class, c1693000u35);
        if (c1693000u352 != null) {
            return c1693000u352;
        }
        return c1693000u35;
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1691600u0p) SettingsManager.getInstance().getValueSafely("playlet_iaa_ui_config", C1691600u0p.class, PlayletIAAUISetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_inner_bill_page_after_pay_experiment", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_inner_payment_buy_panel_cache_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_inner_use_anniex_card", 31744, 0) < 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_inner_use_anniex_card", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_payment_ent_bill_card_experiment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1693240u3T) SettingsManager.getInstance().getValueSafely("playlet_spring_festival_setting", C1693240u3T.class, PlayletSpringFestivalSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_trace_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_trace_unreport_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (String[]) SettingsManager.getInstance().getValueSafely("previous_page_list_for_lv_auto_open_order", String[].class, PreviousPageListForLvAutoOpenOrder.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("series_multiple_type_buy_record_progress", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aweme_listen_scene_vip_allow", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_adaptation_vn_sticker_strategy", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("enable_mix_pay", 1);
        Lazy lazy = MixPaymentSetting.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1694280u59 c1694280u59 = IAPAutoUnlockSetting.LIZ;
        C1694280u59 c1694280u592 = (C1694280u59) settingsManager.getValueSafely("iap_auto_unlock_config", C1694280u59.class, c1694280u59);
        if (c1694280u592 != null) {
            return c1694280u592;
        }
        return c1694280u59;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C20278314Gc c20278314Gc = FeedAdaptationVnGaussianConfig.LIZ;
        C20278314Gc c20278314Gc2 = (C20278314Gc) aBManager.getValueSafely(true, "feed_adaptation_vn_gaussian_config", 31744, C20278314Gc.class, c20278314Gc);
        if (c20278314Gc2 == null) {
            C20278314Gc c20278314Gc3 = FeedAdaptationVnGaussianConfig.LIZ;
            return c20278314Gc;
        }
        return c20278314Gc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("payment_tea_performance_ent_bill_time_out_settings", 6000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("record_screen_for_test", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("switch_video_auto_open_payment_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C2237021CaH) SettingsManager.getInstance().getValueSafely("douyin_trace_monitor_config", C2237021CaH.class, TraceMonitorConfigSetting.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        IPlayerManager iPlayerManagerLJ = C1664560tJD.LIZ.LJ();
        if (iPlayerManagerLJ != null) {
            iPlayerManagerLJ.stopPlay();
        }
        ALog.d("MediaSessionController", "onStop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIILIIL();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_slide_in_pure_mode_page", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pinch_video_scale_follow_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pinch_video_scale_follow_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C20278314Gc c20278314Gc = (C20278314Gc) ABManager.getInstance().getValueSafely(true, "ocr_pile_adaptation_vn_gaussian_config", 31744, C20278314Gc.class, OcrPileAdaptationVnGaussianConfig.LIZ);
        if (c20278314Gc == null) {
            C20278314Gc c20278314Gc2 = FeedAdaptationVnGaussianConfig.LIZ;
            return FeedAdaptationVnGaussianConfig.LIZ;
        }
        return c20278314Gc;
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pinch_view_landscape_entry_position_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("pinch_podcast_recommend_count", 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("pinch_podcast_recommend_per_fetch_num", 9));
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1659020tAH) SettingsManager.getInstance().getValueSafely("pinch_stable_page_configs", C1659020tAH.class, PinchStablePageSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1668110tOw) SettingsManager.getInstance().getValueSafely("pinch_pip_guide_close", C1668110tOw.class, FeedPIPGuideCloseSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_auto_play_ignore_popview", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_auto_play_long_press_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_auto_play_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1697390uAA) ABManager.getInstance().getValueSafely(true, "playlet_auto_play_time_config", 31744, C1697390uAA.class, PlayletAutoPlayTimeConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_feed_top_view_bg_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_sync_aweme_when_quit_pinch_in_playlet", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_bar_show_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "insert_playlet_history_optimize_exp", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_auto_play_preload_prepare_sync", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_auto_play_replace_next_prepare", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "enable_no_preview_playlet_clean_mode", 31744, 0);
        Lazy lazy = PlayletCleanModeForNoPreviewExp.LIZ;
        if (intValue != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MultiSectionConfig multiSectionConfig = PinchViewMultiSectionConfigSetting.LIZ;
        MultiSectionConfig multiSectionConfig2 = (MultiSectionConfig) settingsManager.getValueSafely("pinch_view_multi_section_config", MultiSectionConfig.class, multiSectionConfig);
        if (multiSectionConfig2 == null) {
            MultiSectionConfig multiSectionConfig3 = PinchViewMultiSectionConfigSetting.LIZ;
            return multiSectionConfig;
        }
        return multiSectionConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_continue_insert_ad_interact_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_feed_insert_ad_btn_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_feed_insert_ad_guide", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_inner_more_series_entry_type", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_inner_more_series_entry_type", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_preload_size_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_rts_auto_play_preload_use_new_api", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "playlet_feed_freebtn_preload", 31744, 0);
        Lazy lazy = PlayletFeedFreeBtnPreload.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "playlet_inner_request_params_fix", 31744, 0);
        Lazy lazy = PlayletInnerRequestParamsFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1698320uBf c1698320uBf = SeriesCollectGuideExperiment.LIZ;
        C1698320uBf c1698320uBf2 = (C1698320uBf) aBManager.getValueSafely(true, "series_collection_strategy", 31744, C1698320uBf.class, c1698320uBf);
        if (c1698320uBf2 != null) {
            return c1698320uBf2;
        }
        return c1698320uBf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("playlet_video_dialog_show_opt", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "series_history_time_type", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "series_reload_when_play_failed", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("series_request_error_throw_exception", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_rts_playlet_bottom_bar", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Lazy lazy = SeriesBarNativeEnable.LIZ;
        return Boolean.valueOf(((Boolean) SeriesBarNativeEnable.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "series_lynx_bar_async_load", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ues_series_history_record", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        MapModeKtxKt.runOnUiThread(ColdStartManager.LIZ, 0L, AFLambdaS310S0000000_13.get$arr$(379));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_play_fail_monitor_enable", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1696280u8N(((Boolean) PlayletInnerRequestRetry.LIZJ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1696280u8N(((Boolean) PlayletInnerRequestRetry.LIZJ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Iterator<AbstractC1698820uCT> it = PlayletBootSchedule.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        PlayletBootSchedule.LIZ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_have_copyright", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_fix_mob_error", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C1697460uAH c1697460uAH = PlayletAdDuplicateExperiment.LIZ;
        C1697460uAH c1697460uAH2 = (C1697460uAH) aBManager.getValueSafely(true, "playlet_ad_duplicate", 31744, C1697460uAH.class, c1697460uAH);
        if (c1697460uAH2 == null) {
            C1697460uAH c1697460uAH3 = PlayletAdDuplicateExperiment.LIZ;
            return c1697460uAH;
        }
        return c1697460uAH2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_playlet_ad_loop", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_playlet_allow_inherit_speed", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return (C1697400uAB) ABManager.getInstance().getValueSafely(true, "playlet_auto_play_allow_opt", 31744, C1697400uAB.class, PlayletAutoPlayAllowOpt.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1697380uA9 c1697380uA9 = PlayletBlackScreenFixSetting.LIZ;
        C1697380uA9 c1697380uA92 = (C1697380uA9) settingsManager.getValueSafely("playlet_black_screen_fix_config", C1697380uA9.class, c1697380uA9);
        if (c1697380uA92 != null) {
            return c1697380uA92;
        }
        return c1697380uA9;
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "playlet_choose_episode_pre_render", 31744, 0);
        Lazy lazy = PlayletChooseEpisodePreRenderExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "playlet_enter_page_preload_v2", 31744, 0);
        Lazy lazy = PlayletEnterPagePreloadExpV2.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = false;
        int intValue = SettingsManager.getInstance().getIntValue("playlet_deeplink_preload_core", 0);
        Lazy lazy = PlayletOuterPreloadSetting.LIZ;
        if (intValue == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bg_play_have_copyright", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_playlet_page_clean_info_area", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_page_mask_layer_immersive", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_panel_scale_video", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_playlet_pinch_mode", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_playlet_tab_large_font_mode_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        int[] iArr = SeriesRelatedTagTypeSetting.LIZ;
        int[] iArr2 = (int[]) settingsManager.getValueSafely("from_relate_label_need_not_show_type", int[].class, iArr);
        if (iArr2 == null) {
            int[] iArr3 = SeriesRelatedTagTypeSetting.LIZ;
            return iArr;
        }
        return iArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pinch_bg_play_follow_switch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = PlayletOutDescPopDataSetting.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("playlet_out_desc_pop_data_list", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_bar_enter_disable_auto_panel", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_search_enter_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("playlet_transiion_view_type", 0) != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ReportHistoryApi.Companion companion = ReportHistoryApi.Companion.LIZ;
        return (ReportHistoryApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(ReportHistoryApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "multi_device_live_entry_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_inner_interaction_delay", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_slides_pic_pos_fix", 31744, 1);
        Lazy lazy = SearchSlidesPicPosFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Long.valueOf((long) (ABManager.getInstance().getFloatValue(true, "multi_story_slides_play_duration", 31744, 1.8f) * 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Long.valueOf((long) (ABManager.getInstance().getFloatValue(true, "multi_story_slides_scroll_animation_duration", 31744, 0.7f) * 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Lazy lazy = MultiStorySlidesPlayDurationExperiment.LIZ;
        return Long.valueOf(((Number) MultiStorySlidesPlayDurationExperiment.LIZ.getValue()).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Lazy lazy = MultiStorySlidesScrollDurationExperiment.LIZ;
        return Long.valueOf(((Number) MultiStorySlidesScrollDurationExperiment.LIZ.getValue()).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "new_story_consume_interaction_style_show_im_msg_icon", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicCreationGuideManagerService.class, false);
        if (serviceFromMap != null) {
            return (IMusicCreationGuideManagerService) serviceFromMap;
        }
        return MusicCreationGuideManagerDouyinSingleton.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "video_ratio_error_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_slides_video_play_finish_fix", 31744, 1);
        Lazy lazy = SearchSlidesVideoPlayFinishFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "progress_begin_loading_drag_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_play_when_idle_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_play_when_idle_time_offset_experiment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_play_when_idle_with_preload_limit_experiment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_playlet_incentive_strategy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_component_padding_adjust", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_author", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return String.valueOf(HostProxy.getHostService().getHostContext().getVersionCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_aweme_type_tag", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_bar", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_btn", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_cocreate", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_danmaku", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_inner_timestamp", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_interaction", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_landscape_entrance", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_music", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_outer_timestamp", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_poi_comment_tag", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_risk", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_tag", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_title", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_title_ad_tag", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_opt_verified_icon", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "C2OtherEntranceModel");
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZLLL = 100;
        return cleanModeCommand;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_feed_ui_refine_adjustment", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_preview_single_feed_no_cover_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_publish_life_comment_feed_click_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_publish_life_comment_feed_play_as_note", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_publish_life_comment_feed_rate_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_publish_life_comment_feed_tag_opt_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_publish_life_comment_as_note", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        C776330UQq c776330UQq = AdQuickSlideExpII.LIZ;
        C776330UQq c776330UQq2 = (C776330UQq) aBManager.getValueSafely(true, "ad_quick_slide_exp_ii", 31744, C776330UQq.class, c776330UQq);
        if (c776330UQq2 != null) {
            return c776330UQq2;
        }
        return c776330UQq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        Activity resumedActivity = HostProxy.getHostService().getHostAppService().getResumedActivity();
        if (resumedActivity != null) {
            try {
                String androidId = SettingsEntry.Companion.getAndroidId(resumedActivity, TokenCert.Companion.with("bpea-cloud_game_android_id"));
                if (androidId != null) {
                    return androidId;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.dat59.CloudGameLaunchParam$androidId$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll((Set) AwemeQuickModuleDegradeExp.LIZJ.getValue());
        linkedHashSet.addAll((Set) AwemeQuickModuleDegradeExp.LJ.getValue());
        linkedHashSet.addAll((Set) AwemeQuickModuleDegradeExp.LIZLLL.getValue());
        return linkedHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (!PlayletPlayFailedRefreshSettings.LIZ().LIZLLL() && PlayletPlayFailedRefreshSettings.LIZ().LIZJ() && (PlayletPlayFailedRefreshSettings.LIZ().LJIILLIIL() || PlayletPlayFailedRefreshSettings.LIZ().LJIIJJI())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (!PlayletPlayFailedRefreshSettings.LIZ().LIZLLL() && PlayletPlayFailedRefreshSettings.LIZ().LIZJ() && PlayletPlayFailedRefreshSettings.LIZ().LJIILLIIL() && !PlayletPlayFailedRefreshSettings.LIZ().LJIIJJI()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        if (!((Boolean) CompilationScaleVideoExp.LIZIZ.getValue()).booleanValue() && !((Boolean) CompilationScaleVideoExp.LIZJ.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1664480tJ5 c1664480tJ5 = PhotoDetailCropExperiment.LIZ;
            C1664480tJ5 c1664480tJ52 = (C1664480tJ5) aBManager.getValueSafely(true, "photo_detail_crop", 31744, C1664480tJ5.class, c1664480tJ5);
            if (c1664480tJ52 != null) {
                return c1664480tJ52;
            }
            return c1664480tJ5;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ab.PhotoDetailCropExperiment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return PhotoDetailCropExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "optimize_seek_bar_alpha", 31744, 0) == 0 || ABManager.getInstance().getIntValue(true, "optimize_seek_bar_alpha", 31744, 0) == 5) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "optimize_seek_bar_alpha", 31744, 0) == 4 || ABManager.getInstance().getIntValue(true, "optimize_seek_bar_alpha", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        return new C1672580tW9(R.drawable.__res_0x7f082f42, R.drawable.__res_0x7f082f4a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#13C15A"), -1, C2253641D2p.LIZIZ.LJJIJIIJI().LIZ(IRenameManager.RecommendEntranceScene.LONG_PRESS_PANEL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!MultiDeviceResumeUtils.LIZIZ ? !(MultiDeviceResumeExperiment.LIZJ().LJIILIIL() == 1 || MultiDeviceResumeExperiment.LIZJ().LJIILJJIL() == 1) : !(MultiDeviceResumeExperiment.LIZJ().LJIIIIZZ() == 1 || MultiDeviceResumeExperiment.LIZJ().LJIIIZ() == 1)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!MultiDeviceResumeUtils.LIZIZ ? !(MultiDeviceResumeExperiment.LIZJ().LJIILL() == 1 || MultiDeviceResumeExperiment.LIZJ().LJIILLIIL() == 1) : !(MultiDeviceResumeExperiment.LIZJ().LJIIJ() == 1 || MultiDeviceResumeExperiment.LIZJ().LJIIJJI() == 1)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z = true;
        if (!MultiDeviceResumeUtils.LIZIZ ? MultiDeviceResumeExperiment.LIZJ().LJIIZILJ() != 1 : MultiDeviceResumeExperiment.LIZJ().LJIIL() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = MultiDeviceResumeExperiment.LIZ;
        C1679540thN c1679540thN = (C1679540thN) aBManager.getValueSafely(true, "multi_device_resume", 31744, C1679540thN.class, null);
        if (c1679540thN == null) {
            return new C1679540thN(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5000L, 5, 11, 17, 3, 30, 0, 0, 1, 8, 1);
        }
        return c1679540thN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        QLiveData<Boolean> qLiveData;
        if (((Boolean) PadFixAutoPlayModeExperiment.LIZ.getValue()).booleanValue()) {
            qLiveData = new QLiveData<Boolean>() { // from class: X.0gnM
                @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
                public final void postValue(Boolean bool) {
                    if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), QLiveData.Companion.getMainThread())) {
                        super.setValue(bool);
                    } else {
                        super.postValue(bool);
                    }
                }
            };
        } else {
            qLiveData = new QLiveData<>();
        }
        AutoNextViewModel.e.getClass();
        qLiveData.postValue(Boolean.valueOf(C1670810tTI.LIZIZ()));
        return qLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        IABParcelWrapperService.LIZ.getClass();
        IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
        AutoPlayExperiment.LIZ.getClass();
        AutoPlayConfig autoPlayConfig = AutoPlayExperiment.LIZIZ;
        AutoPlayConfig autoPlayConfig2 = (AutoPlayConfig) iABParcelWrapperServiceLIZ.LIZIZ(false, AutoPlayExperiment.class, AutoPlayConfig.class, autoPlayConfig);
        if (autoPlayConfig2 == null && (autoPlayConfig2 = (AutoPlayConfig) ABManager.getInstance().getValueSafely(true, "feed_auto_play_config", 31744, AutoPlayConfig.class, AutoPlayExperiment.LIZJ)) == null) {
            return autoPlayConfig;
        }
        return autoPlayConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        CleanTiming[] cleanTimingArrValues = CleanTiming.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(cleanTimingArrValues.length), 16));
        for (CleanTiming cleanTiming : cleanTimingArrValues) {
            linkedHashMap.put(Integer.valueOf(cleanTiming.getValue()), cleanTiming);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ShowTiming[] showTimingArrValues = ShowTiming.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(showTimingArrValues.length), 16));
        for (ShowTiming showTiming : showTimingArrValues) {
            linkedHashMap.put(Integer.valueOf(showTiming.getValue()), showTiming);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean zLIZ = PhonePIPExperiment.LIZ();
        Float fValueOf = Float.valueOf(0.56f);
        if (zLIZ) {
            return new Pair(Float.valueOf(0.35f), fValueOf);
        }
        return new Pair(Float.valueOf(0.4f), fValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        PadPIPHelper.LIZ.getClass();
        boolean z = false;
        if (PadPIPHelper.LIZJ() && PadPIPHelper.LJ(false) && !AppMonitor.INSTANCE.isAppBackground() && PadPIPHelper.LJI) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        int i = SeekBarAnimateState.LJJJLL;
        int i2 = SeekBarAnimateState.LJJLIIIJ;
        int i3 = SeekBarAnimateState.LJJLIIIIJ;
        int i4 = SeekBarAnimateState.LJJJLZIJ;
        int i5 = SeekBarAnimateState.LJJJZ;
        return new SeekBarAnimateState(1, 0.0f, 0.0f, C217800lx.LIZ, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, i, i2, i3, 0L, 0, i4, i5, 0.0f, 0.0f, false, SeekBarAnimateState.LJJIII, 4278242500L, 0, 7575702);
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        FeedColouringConfig feedColouringConfig = (FeedColouringConfig) ABManager.getInstance().getValueSafely(true, "feed_colouring_ab", 31744, FeedColouringConfig.class, FeedColouringExperiment.LIZ);
        if (feedColouringConfig == null) {
            return new FeedColouringConfig(false, false, true, false, 0.175f, 25.0f, 100, 1, 5, 0);
        }
        return feedColouringConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        MixWatchedReportApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(MixWatchedReportApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (MixWatchedReportApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1686800tt5 c1686800tt5 = MLChannelPlayableCardMuteSettings.LIZ;
            C1686800tt5 c1686800tt52 = (C1686800tt5) aBManager.getValueSafely(true, "ml_video_channel_mute_strategy", 31744, C1686800tt5.class, c1686800tt5);
            if (c1686800tt52 == null) {
                C1686800tt5 c1686800tt53 = MLChannelPlayableCardMuteSettings.LIZ;
                return c1686800tt5;
            }
            return c1686800tt52;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLChannelPlayableCardMuteSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1686800tt5 c1686800tt54 = MLChannelPlayableCardMuteSettings.LIZ;
            return MLChannelPlayableCardMuteSettings.LIZ;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        int i;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (MLChannelPerfOpt1.LIZ().LIZ() == 1) {
            if (CardUIOpt2.LIZ()) {
                i = R.layout.__res_0x7f0d25f5;
            } else {
                i = R.layout.__res_0x7f0d25f4;
            }
            return Integer.valueOf(i);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        C1695780u7Z c1695780u7Z = (C1695780u7Z) ABManager.getInstance().getValueSafely(true, "bill_page_data_pre_caching", 31744, C1695780u7Z.class, IAPBillPagePreCacheConfig.LIZ);
        boolean z = false;
        if (c1695780u7Z != null && c1695780u7Z.LIZJ() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        try {
            return (C1675180taL) ABManager.getInstance().getValueSafely(true, "ad_weak_style_component_position_", 31744, C1675180taL.class, WeakStyleComponentShowPositionExp.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.set.WeakStyleComponentShowPositionExp$weakStyleHideDescBean$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1675180taL c1675180taL = WeakStyleComponentShowPositionExp.LIZ;
            return WeakStyleComponentShowPositionExp.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        String strLJIIIZ = FeedAdaptationVnGaussianConfig.LIZ().LJIIIZ();
        if (StringExtKt.isNotNullOrEmpty(strLJIIIZ)) {
            Intrinsics.checkNotNull(strLJIIIZ);
            return StringsKt__StringsKt.split$default((CharSequence) strLJIIIZ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        return listEmptyList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        String strLJIIIZ = OcrPileAdaptationVnGaussianConfig.LIZ().LJIIIZ();
        if (!TextUtils.isEmpty(strLJIIIZ)) {
            Intrinsics.checkNotNull(strLJIIIZ);
            return StringsKt__StringsKt.split$default((CharSequence) strLJIIIZ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        return listEmptyList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "C2PreviewViewModel");
        cleanModeCommand.LIZIZ();
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZLLL = 100;
        cleanModeCommand.LJFF = false;
        cleanModeCommand.LJIIIZ = HpC2FeedAnimationOpt.LIZ();
        cleanModeCommand.LJ().LJIIIZ = HpC2FeedAnimationOpt.LIZ();
        return cleanModeCommand;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "C2PreviewViewModel");
        cleanModeCommand.LIZ();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.id.jm));
        cleanModeCommand.LJIIIIZZ(arrayList);
        cleanModeCommand.LIZLLL = 100;
        cleanModeCommand.LJFF = false;
        cleanModeCommand.LJIIIZ = HpC2FeedAnimationOpt.LIZ();
        cleanModeCommand.LJ().LJIIIZ = HpC2FeedAnimationOpt.LIZ();
        return cleanModeCommand;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ArrayList arrayList = new ArrayList();
        if (TimingClosePlayActionAB.LIZJ) {
            arrayList.add(new LivePlayAction());
        }
        if (TimingClosePlayActionAB.LIZLLL) {
            arrayList.add(new ListeningAwemePlayAction());
        }
        arrayList.add(new InterfaceC1319060kJx() { // from class: X.0tQG
            @Override // X.InterfaceC1319060kJx
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1319060kJx
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1319060kJx
            public final boolean tryPause() {
                C1683230tnK c1683230tnK = C1683230tnK.LIZIZ;
                if (c1683230tnK.LJIIL()) {
                    c1683230tnK.LJIIIZ();
                    return true;
                }
                return false;
            }
        });
        arrayList.add(new InterfaceC1319060kJx() { // from class: X.0tnJ
            @Override // X.InterfaceC1319060kJx
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1319060kJx
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1319060kJx
            public final boolean tryPause() {
                C09DR player;
                OIPiPService.LIZ.getClass();
                if (C1683240tnL.LIZ().LJJIFFI()) {
                    InterfaceC1684230tow interfaceC1684230towLIZLLL = C1683240tnL.LIZ().LIZLLL();
                    if (interfaceC1684230towLIZLLL != null && (player = interfaceC1684230towLIZLLL.getPlayer()) != null) {
                        player.pause();
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
        if (PortraitSupportTimingCloseExp.LIZ()) {
            arrayList.add(new InterfaceC1319060kJx() { // from class: X.0tPD
                @Override // X.InterfaceC1319060kJx
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1319060kJx
                public final boolean LIZ() {
                    boolean z = BgPlayHelper.LIZ;
                    return BgPlayHelper.LIZ;
                }

                @Override // X.InterfaceC1319060kJx
                public final boolean tryPause() {
                    if (BgPlayHelper.LIZ) {
                        ((LiveData) BgPlayHelper.LIZJ.getValue()).postValue(Boolean.TRUE);
                        return true;
                    }
                    return false;
                }
            });
            arrayList.add(new InterfaceC1319060kJx() { // from class: X.0tU1
                @Override // X.InterfaceC1319060kJx
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1319060kJx
                public final boolean LIZ() {
                    VideoPlayManager.LIZ.getClass();
                    return VideoPlayManager.LJFF;
                }

                @Override // X.InterfaceC1319060kJx
                public final boolean tryPause() {
                    if (LIZ()) {
                        VideoPlayManager.LIZ.getClass();
                        VideoPlayManager.LIZ().postValue(Boolean.TRUE);
                        return true;
                    }
                    return false;
                }
            });
            arrayList.add(new InterfaceC1319060kJx() { // from class: X.0tBV
                @Override // X.InterfaceC1319060kJx
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1319060kJx
                public final boolean LIZ() {
                    return FeedPinchService.INSTANCE.getPIPService().isInPIPMode(ActivityStack.getTopActivity());
                }

                @Override // X.InterfaceC1319060kJx
                public final boolean tryPause() {
                    if (LIZ()) {
                        FeedPinchService.INSTANCE.getPIPService().tryPausePinchPiPPlay();
                        return true;
                    }
                    return false;
                }
            });
            arrayList.add(new InterfaceC1319060kJx() { // from class: X.0tBU
                @Override // X.InterfaceC1319060kJx
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1319060kJx
                public final boolean LIZ() {
                    return FeedPinchService.INSTANCE.getMobPinchBgHelper().LIZLLL();
                }

                @Override // X.InterfaceC1319060kJx
                public final boolean tryPause() {
                    if (LIZ()) {
                        FeedPinchService.INSTANCE.getPIPService().tryPausePinchSoundPlay();
                        return true;
                    }
                    return false;
                }
            });
            arrayList.add(new InterfaceC1319060kJx() { // from class: X.0tPC
                @Override // X.InterfaceC1319060kJx
                public final boolean LIZ() {
                    return XrtcProxyServiceImpl.LJJIJ().isInAvCall();
                }

                @Override // X.InterfaceC1319060kJx
                public final void LIZIZ() {
                    IPlayerManager iPlayerManagerLLJZ;
                    if (XrtcProxyServiceImpl.LJJIJ().isInAvCall() && (iPlayerManagerLLJZ = FeedLiveShareServiceImpl.LJIIL().LJII().LLJZ()) != null) {
                        iPlayerManagerLLJZ.resumePlay();
                    }
                }

                @Override // X.InterfaceC1319060kJx
                public final boolean tryPause() {
                    if (XrtcProxyServiceImpl.LJJIJ().isInAvCall()) {
                        IPlayerManager iPlayerManagerLLJZ = FeedLiveShareServiceImpl.LJIIL().LJII().LLJZ();
                        if (iPlayerManagerLLJZ != null) {
                            iPlayerManagerLLJZ.LJIIIZ();
                            return true;
                        }
                        return true;
                    }
                    return false;
                }
            });
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$295(kotlin.jvm.internal.AFLambdaS331S0000000_33 r3) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils.LIZIZ
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L2a
            X.0thN r0 = com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment.LIZJ()
            int r0 = r0.LJIIIIZZ()
            if (r0 != r2) goto L28
            r1 = 1
        L11:
            X.0thN r0 = com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment.LIZJ()
            int r0 = r0.LJIIIZ()
            if (r0 != r2) goto L26
            r0 = 1
        L1c:
            if (r1 == 0) goto L4b
            if (r0 != 0) goto L21
            r3 = 1
        L21:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            return r0
        L26:
            r0 = 0
            goto L1c
        L28:
            r1 = 0
            goto L11
        L2a:
            X.0thN r0 = com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment.LIZJ()
            int r0 = r0.LJIILIIL()
            if (r0 != r2) goto L46
            r1 = 1
        L35:
            X.0thN r0 = com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment.LIZJ()
            int r0 = r0.LJIILJJIL()
            if (r0 == r2) goto L40
            r2 = 0
        L40:
            if (r1 == 0) goto L48
            if (r2 != 0) goto L21
            r3 = 2
            goto L21
        L46:
            r1 = 0
            goto L35
        L48:
            if (r2 == 0) goto L21
            goto L4d
        L4b:
            if (r0 == 0) goto L21
        L4d:
            r3 = 3
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS331S0000000_33.invoke$295(kotlin.jvm.internal.AFLambdaS331S0000000_33):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        DanmakuParams.Builder builder = new DanmakuParams.Builder(-1, "", (String) LandscapeDanmakuModuleKt.LIZ.getValue());
        Intrinsics.checkNotNullParameter(DanmakuStyle.Emoji, "<set-?>");
        builder.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        builder.LIZJ = new InterfaceC848430X9y() { // from class: X.0tuA
        };
        AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = AFLambdaS385S0000000_27.get$arr$(83);
        Intrinsics.checkNotNullParameter(aFLambdaS385S0000000_27, "<set-?>");
        builder.LIZLLL = aFLambdaS385S0000000_27;
        QUIModule qUIModuleE0 = DanmakuService.LIZ().e0(builder.LIZ());
        if (qUIModuleE0 != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(qUIModuleE0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        boolean z;
        Lazy lazy = PadLandscapeInterceptExperiment.LIZ;
        if (((Number) lazy.getValue()).longValue() <= 0) {
            return Boolean.FALSE;
        }
        if (((Number) PadLandscapeInterceptExperiment.LIZIZ.getValue()).intValue() >= 0 && ((Number) lazy.getValue()).longValue() % 100 <= ((Number) r2.getValue()).intValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS331S0000000_33 aFLambdaS331S0000000_33) {
        ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
        concurrentHashSet.add(AFLambdaS446S0000000_33.get$arr$(13));
        concurrentHashSet.add(AFLambdaS446S0000000_33.get$arr$(14));
        concurrentHashSet.add(AFLambdaS454S0000000_40.get$arr$(2));
        concurrentHashSet.add(AFLambdaS446S0000000_33.get$arr$(15));
        concurrentHashSet.add(AFLambdaS446S0000000_33.get$arr$(16));
        concurrentHashSet.add(AFLambdaS444S0000000_31.get$arr$(3));
        concurrentHashSet.add(AFLambdaS446S0000000_33.get$arr$(17));
        concurrentHashSet.add(AFLambdaS446S0000000_33.get$arr$(18));
        concurrentHashSet.add(AFLambdaS446S0000000_33.get$arr$(19));
        concurrentHashSet.add(AFLambdaS459S0000000_44.get$arr$(1));
        concurrentHashSet.add(AFLambdaS459S0000000_44.get$arr$(2));
        concurrentHashSet.add(AFLambdaS459S0000000_44.get$arr$(3));
        concurrentHashSet.add(AFLambdaS446S0000000_33.get$arr$(12));
        concurrentHashSet.add(AFLambdaS459S0000000_44.get$arr$(4));
        concurrentHashSet.add(AFLambdaS459S0000000_44.get$arr$(5));
        concurrentHashSet.add(AFLambdaS459S0000000_44.get$arr$(6));
        return concurrentHashSet;
    }
}
