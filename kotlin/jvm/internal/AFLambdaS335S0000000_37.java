package kotlin.jvm.internal;

import X.AbstractC1877520yqh;
import X.AbstractC1886330z4u;
import X.C02A8;
import X.C084N;
import X.C0DZ4;
import X.C0I35;
import X.C0REJ;
import X.C0TRM;
import X.C1039903vG;
import X.C1257550iik;
import X.C1294660jgb;
import X.C1578430r4I;
import X.C1646450sq0;
import X.C16PI;
import X.C16PJ;
import X.C16PK;
import X.C1776050wD2;
import X.C1776100wD7;
import X.C1868110ybW;
import X.C1868230ybi;
import X.C1869730ye8;
import X.C1869740ye9;
import X.C1870220yev;
import X.C1870410yfE;
import X.C1871120ygN;
import X.C1871140ygP;
import X.C1874850ymO;
import X.C1874990ymc;
import X.C1875260yn3;
import X.C1875350ynC;
import X.C1875690ynk;
import X.C1876070yoM;
import X.C1876420yov;
import X.C1876650ypI;
import X.C1877050ypw;
import X.C1877260yqH;
import X.C1878670ysY;
import X.C1879350yte;
import X.C1880950ywE;
import X.C1880960ywF;
import X.C1882030yxy;
import X.C1882320yyR;
import X.C1882410yya;
import X.C1885100z2v;
import X.C1886450z56;
import X.C1886500z5B;
import X.C1886740z5Z;
import X.C1886800z5f;
import X.C1887670z74;
import X.C1889540zA5;
import X.C1891560zDL;
import X.C1891790zDi;
import X.C1891800zDj;
import X.C1891810zDk;
import X.C1891840zDn;
import X.C1891860zDp;
import X.C1892030zE6;
import X.C1892100zED;
import X.C1892110zEE;
import X.C1893900zH7;
import X.C1893910zH8;
import X.C1893920zH9;
import X.C1893930zHA;
import X.C1893940zHB;
import X.C1893980zHF;
import X.C1894210zHc;
import X.C1896870zLu;
import X.C1897750zNK;
import X.C1897830zNS;
import X.C1899940zQr;
import X.C1901360zT9;
import X.C1901530zTQ;
import X.C1901620zTZ;
import X.C1903730zWy;
import X.C1905200zZL;
import X.C1905280zZT;
import X.C1905290zZU;
import X.C1910570zi0;
import X.C1912440zl1;
import X.C1912680zlP;
import X.C1913300zmP;
import X.C1913330zmS;
import X.C1913810znE;
import X.C1917940ztt;
import X.C2231721CGh;
import X.C2268221DjV;
import X.C345801Ft;
import X.C404340FmX;
import X.C568030M9m;
import X.C787050UnM;
import X.C802890VUu;
import X.C887703Se;
import X.C966890b9w;
import X.InterfaceC1007190cCw;
import X.InterfaceC1094830eUI;
import X.InterfaceC1875480ynP;
import X.InterfaceC1876460yoz;
import X.InterfaceC1876500yp3;
import X.InterfaceC1876660ypJ;
import X.InterfaceC1876750ypS;
import X.InterfaceC1876850ypc;
import X.InterfaceC1877530yqi;
import X.InterfaceC1880970ywG;
import X.InterfaceC1886110z4Y;
import X.InterfaceC1886340z4v;
import X.InterfaceC1887790z7G;
import X.InterfaceC1888400z8F;
import X.InterfaceC1888980z9B;
import X.InterfaceC1889020z9F;
import X.InterfaceC1889190z9W;
import X.InterfaceC1890420zBV;
import X.InterfaceC1890590zBm;
import X.InterfaceC1890620zBp;
import X.InterfaceC1905930zaW;
import X.InterfaceC1906730zbo;
import X.InterfaceC1909750zgg;
import X.InterfaceC1910360zhf;
import X.InterfaceC1910370zhg;
import X.InterfaceC1911280zj9;
import X.InterfaceC1912230zkg;
import X.InterfaceC1913850znI;
import X.InterfaceC1914350zo6;
import X.InterfaceC1915970zqi;
import X.InterfaceC1916270zrC;
import X.InterfaceC2262508my;
import X.InterfaceC674420QQr;
import X.InterfaceC674440QQt;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import cn.everphoto.core.SingleContext;
import cn.everphoto.core.cvinfo.cache.AssetCVInfoRepositoryImpl;
import cn.everphoto.core.localmedia.Asset;
import cn.everphoto.model.AssetCVBean;
import cn.everphoto.model.MomentBean;
import cn.everphoto.onekey.OneKeySchedulerImpl;
import cn.everphoto.onekey.dicomponent.OneKeyComponents;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.clientai.feature.cloud.CloudFeatureCenterAPI;
import com.bytedance.android.ec.core.imagex.ImageExperiments;
import com.bytedance.android.ec.core.imagex.common.ImageUrlParser;
import com.bytedance.android.ec.core.imagex.opt.ECImageMainHandlerOpt;
import com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt;
import com.bytedance.android.ec.core.imagex.opt.ImageXModifyConfig;
import com.bytedance.android.ec.core.imagex.tmplConv.ECImageXUrlEditorImpl;
import com.bytedance.android.ec.core.imagex.tmplConv.TmplConvConfig;
import com.bytedance.android.ec.core.slice.ectag.ECTagViewWrapper;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.ECImageLoadConfig;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.api.SlcEnvInfo;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.AsyncDeferredReleaser;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.DownloadUIView;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.GameFeedVideoView;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.GamecpCGLynxView;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.GamecpUIList;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.GamecpUIView;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpHierarchyPicker.GamecpPickerLynxView;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpWaveProgress.GamecpWaveProgressLynxView;
import com.bytedance.android.livesdk.dslservice.slice.cache.GlobalExprParseContext;
import com.bytedance.android.livesdk.livecommerce.tag.ECTagLiveLoader;
import com.bytedance.android.shopping.anchorv3.commentv2.abtest.CommentSlicePreloadInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.RecommendImpl;
import com.bytedance.creationkit.domainservice.cache.AppDatabase;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.jni.NPRecommendScene;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.powerpreload.task.TaskManager;
import com.bytedance.ies.powerpreload.trigger.Trigger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettingsProvider;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.exception.DitoNetworkException;
import com.bytedance.ies.ugc.aweme.dito.exception.DitoWarnThrowable;
import com.bytedance.ies.ugc.aweme.dito.exception.NetworkClientErrorThrowable;
import com.bytedance.ies.ugc.aweme.dito.exception.NetworkErrorException;
import com.bytedance.ies.ugc.aweme.dito.exception.NetworkNotAvailableException;
import com.bytedance.ies.ugc.aweme.dito.exception.NetworkServerErrorThrowable;
import com.bytedance.ies.ugc.aweme.dito.exception.NetworkUndefineErrorException;
import com.bytedance.ies.ugc.aweme.dito.log.error.API_REQUEST_CLIENT_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.API_REQUEST_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.API_REQUEST_NETWORK_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.API_REQUEST_OTHER_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.API_REQUEST_SERVER_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.NoResponseDitoPageException;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.ugc.aweme.dito.performance.DitoPerformanceSwitch;
import com.bytedance.ies.ugc.aweme.dito.provider.DitoSpiComponentManager;
import com.bytedance.ies.ugc.aweme.dito.request.ChunkHandler;
import com.bytedance.ies.ugc.aweme.dito.settings.DitoSettings;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.network.ClassroomHostNetwork;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.keva.Keva;
import com.bytedance.librarian.Librarian;
import com.bytedance.lighten.core.config.ILightenConfigOutService;
import com.bytedance.lighten.core.config.ILightenConfigOutServiceKt;
import com.bytedance.lighten.loader.ImagePipelineOutService;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.host.tempo2.preload.TempoPreloadHelper;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.pdp.opt.GoodsDetailOptManager;
import com.bytedance.locallife.poi.experiment.PoiChunkDelayStrategyExperiment;
import com.bytedance.locallife.poi.experiment.PoiTempo2JsonConfig;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.bytedance.locallife.poi.utils.backtopage.PageStackLifecycle;
import com.bytedance.locallife.tempo2.env.Tempo2ConfigAB;
import com.bytedance.locallife.tempo2.global.TempoGlobalProps;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.common.internal.Supplier;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.core.ExecutorSupplier;
import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import com.facebook.imagepipeline.decoder.ImageDecoderConfig;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.fackbook.drawee.IDraweeConfigOutService;
import com.fackbook.imagepipeline.DefaultImagepipelineConfig;
import com.fackbook.imagepipeline.IImagePipelineOutService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ttve.model.refactor.VEAlgorithmInitParams;
import com.ss.android.ttve.model.refactor.VEAlgorithmSuperParams;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ab.FrescoInvalidateOptAB;
import com.ss.android.ugc.aweme.ab.ImageCacheActivityWhiteList;
import com.ss.android.ugc.aweme.ab.ImageOptAB;
import com.ss.android.ugc.aweme.ab.ImageThreadAB;
import com.ss.android.ugc.aweme.ab.image.AnimCallBackAB;
import com.ss.android.ugc.aweme.ab.image.ProgressUpdateOptAB;
import com.ss.android.ugc.aweme.aitext.AiTextStickerConfigureExperiment;
import com.ss.android.ugc.aweme.album.AlbumKitInitializer;
import com.ss.android.ugc.aweme.album.AlbumKitInitializer$initAlbumKit$1$2$2;
import com.ss.android.ugc.aweme.album.repo.compat.DefaultDateTimeFilter;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.c2feed.exp.C2BottomTabEntranceCacheExp;
import com.ss.android.ugc.aweme.dito.performance.PerformanceGatherStage;
import com.ss.android.ugc.aweme.enterprise.messagecard.api.EnterpriseMessageCardApi;
import com.ss.android.ugc.aweme.exp.SearchCustomImageCacheExp;
import com.ss.android.ugc.aweme.experiment.ABLiveGiftCustomCacheExperiment;
import com.ss.android.ugc.aweme.experiment.ABLiveInteractCustomCacheExperiment;
import com.ss.android.ugc.aweme.experiment.ABUserProfileCustomDisk;
import com.ss.android.ugc.aweme.experiment.FrescoInitOpt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.IMDiskCacheOpt;
import com.ss.android.ugc.aweme.experiment.ImFrescoDiskCacheOptimizeExp;
import com.ss.android.ugc.aweme.experiment.ImFrescoPrivateCacheSetting;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.TetrisLogEnable;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.helper.imagex.CommoditySearchImageExperiments;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.streak.settings.StreakPetWidgetDowngradeDeviceSettings;
import com.ss.android.ugc.aweme.im.streak.settings.StreakPetWidgetDowngradeSizeSettings;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWebpDowngradeStrategy;
import com.ss.android.ugc.aweme.image.ABDiskCacheEvictRatio;
import com.ss.android.ugc.aweme.image.LightenConfigSetting;
import com.ss.android.ugc.aweme.image.LightenInitConfig;
import com.ss.android.ugc.aweme.image.experiment.ABBigImgMemoryCache;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoAnimOptConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoAutoSr;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoCacheKeyHostOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoCacheKeyOptConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoControllerListener;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoDiskCacheConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoDiskCacheCountOptConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoExceedTheLimitBitmapMonitorConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoFadeDurationConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoGlobalSharpConfigOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoImageRequestOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestAddHeaderOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestAddSecHeaderOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestPriorityOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestUrlSortOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoSROptV2;
import com.ss.android.ugc.aweme.image.experiment.ABHangoutHistoryCustomCache;
import com.ss.android.ugc.aweme.image.experiment.ABHeifUrlReplace;
import com.ss.android.ugc.aweme.image.experiment.ABIgnoreCacheOnlyFirst;
import com.ss.android.ugc.aweme.image.experiment.ABImageConfigExperimentsOpt;
import com.ss.android.ugc.aweme.image.experiment.ABMLVideoImageCustomCache;
import com.ss.android.ugc.aweme.image.experiment.ABMaxMemoryCacheSize;
import com.ss.android.ugc.aweme.image.experiment.ABReplaceImageHost;
import com.ss.android.ugc.aweme.image.experiment.ABSearchCustomCache;
import com.ss.android.ugc.aweme.image.experiment.ABSharpInitConfig;
import com.ss.android.ugc.aweme.image.experiment.ControllerListenerConfig;
import com.ss.android.ugc.aweme.image.experiment.FrescoAutoSrConfig;
import com.ss.android.ugc.aweme.image.experiment.FrescoCacheKeyHostOpt;
import com.ss.android.ugc.aweme.image.experiment.FrescoCacheKeyOptConfig;
import com.ss.android.ugc.aweme.image.experiment.FrescoDiskCacheConfig;
import com.ss.android.ugc.aweme.image.experiment.FrescoDiskCacheCountOptConfig;
import com.ss.android.ugc.aweme.image.experiment.FrescoFadeDurationConfig;
import com.ss.android.ugc.aweme.image.experiment.HeifUrlReplaceConfig;
import com.ss.android.ugc.aweme.image.experiment.ReplaceImageHostConfig;
import com.ss.android.ugc.aweme.image.experiment.SearchImageCustomCacheConfig;
import com.ss.android.ugc.aweme.image.experiment.SharpInitConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.music.service.IMusicHttpsSwitch;
import com.ss.android.ugc.aweme.net.DraweeConfigOutService;
import com.ss.android.ugc.aweme.net.FrescoTeaManager;
import com.ss.android.ugc.aweme.net.LightenConfigService;
import com.ss.android.ugc.aweme.poi.api.PoiSearchApiManager;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import com.ss.android.ugc.aweme.poi.settings.PoiAnchorPreloadAb;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService;
import com.ss.android.ugc.aweme.property.AlbumImportConfig;
import com.ss.android.ugc.aweme.property.AlbumPreviewImportConfig;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.LocalFeatureAnalysisVeC3Experiment;
import com.ss.android.ugc.aweme.property.OneClickFilmSpeedUpAll;
import com.ss.android.ugc.aweme.property.TarotExtractFrameNewRatioConfig;
import com.ss.android.ugc.aweme.property.TemplateFollowSupportCropHighLightTime;
import com.ss.android.ugc.aweme.property.WeakNetworkAlbumAutoFilmConfig;
import com.ss.android.ugc.aweme.property.WeakNetworkAlbumAutoFilmConfigModel;
import com.ss.android.ugc.aweme.qrcode.experiment.ScanJsbRefactorSettings;
import com.ss.android.ugc.aweme.qrcode.experiment.ShootScanOtherEntranceBlockList;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.services.MusicHttpsSwitch;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.external.ability.ILargeTransactionService;
import com.ss.android.ugc.aweme.servicimpl.binding.MaterialBindingNetApi;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.StoryRingGradientConfig;
import com.ss.android.ugc.aweme.setting.StoryRingGradientSettings;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerContainerScene;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.widget.NoOpBitmapReleaser;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor;
import com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessenger;
import com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBService;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.EditPageGenericTemplatePanelRecommendCount;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.GeneralPostFetchCategoryConfig;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmDataCount;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmPanelName;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmVeFrameRatio;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolEditAlbumAutoFilmBackResumeOptimize;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask.DownloadTemplateNodeTask;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.CameraPositionTagRpcApi;
import com.ss.android.ugc.aweme.trade.goods.img.GDImagePreloadOptions;
import com.ss.android.ugc.aweme.trade.goods.img.GoodsDetailImagePreloadToMemAB;
import com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld;
import com.ss.android.ugc.aweme.video.util.DeletedCacheRecordManager;
import com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager;
import com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisRecommendConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlideGenericTemplateRightDefaultName;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsSmartAlbumVEExtractorRatio;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.music.MusicApi;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextApi;
import com.ss.android.ugc.tools.large.transaction.KevaDiskCache;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEMomentsAlgorithm;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.io.FileInputStream;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class AFLambdaS335S0000000_37 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(776);
    public final int $t;

    public static AFLambdaS335S0000000_37 get$arr$(int i) {
        AFLambdaS335S0000000_37 aFLambdaS335S0000000_37 = (AFLambdaS335S0000000_37) arr$.get(i);
        if (aFLambdaS335S0000000_37 != null) {
            return aFLambdaS335S0000000_37;
        }
        arr$.compareAndSet(i, null, new AFLambdaS335S0000000_37(i));
        return (AFLambdaS335S0000000_37) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "预加载完成";
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "命中完全预加载";
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "进行原型树解析树";
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ECTagViewWrapper SlcRenderContext is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ECTagViewWrapper the result of getting the url of the ectag template is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "context 不是一个 Activity context";
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ECTagViewWrapper SlcRenderContext is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "checkInitKeyboardMonitor method, contentView is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "cancel previous load!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "error converting map to json string";
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "cancel previous load!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "no preloading Task now !";
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "need wait component job!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "quit component build wait!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "enter 10s,force quit!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "error converting map to json string";
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "no need wait component job!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "CancellationException when build component!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ExecutionException when build component!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "预加载完成";
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "finish full preload!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "miss full preload!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "命中完全预加载";
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "hit full preload!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "no size info";
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "进行原型树解析树";
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "scroll content view is not null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "width or height is 0,reset to style value";
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "reset aspect-ratio to undefined";
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ban dirty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "start ban dirty when set padding";
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "stop ban dirty when set padding";
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "onFinalImageSet image is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "newCloseableImage is not null,but newDrawable is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ECTag data version not compatible,dataType:slice";
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ECTag data version not compatible,dataType:feature";
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "SlcECTagGroupElementView#onLayout layoutBuilder is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "SlcECTagGroupElementView#setPadding layoutBuilder is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ECTagGroup parse splitter to ISlcElement happen error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ECTagGroup parse tag_group_data to Map happen error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "measureView is not of SlcECTagGroupElementView type";
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "SlcECTagGroupLayoutBuilder is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "The children of the ECTagGroup must be of ECTag type";
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "childAtView cannot get BaseSlcViewManager";
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C0I35() { // from class: X.0yvu
            @Override // X.C0I35
            public final void LIZ(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ToolsLogUtil.e(C418110GKw.LIZIZ, "AlbumKit", e);
            }

            @Override // X.C0I35
            public final void d(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ToolsLogUtil.d(C418110GKw.LIZIZ, "AlbumKit", msg);
            }

            @Override // X.C0I35
            public final void e(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ToolsLogUtil.e(C418110GKw.LIZIZ, "AlbumKit", msg);
            }

            @Override // X.C0I35
            public final void i(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ToolsLogUtil.i(C418110GKw.LIZIZ, "AlbumKit", msg);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "viewManager is not SlcECTagElementViewManager";
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "childAtView cannot get BaseSlcViewManager";
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "ectagRootYogaNode is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "childAt cannot get BaseSlcViewManager";
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "childAt is SlcECTagElementView type but cannot get BaseSlcViewManager";
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return C1899940zQr.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "childAtView cannot get BaseSlcViewManager";
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "event put custom_params happen error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "error converting map to json string";
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "createNodeForChild: check virtualViewId failed";
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "Callbacks must add text or a content description in createNodeForVirtualChild";
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "Callbacks must not add ACTION_ACCESSIBILITY_FOCUS  in createNodeForVirtualChild";
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in createNodeForVirtualChild";
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "SlcKeyboardMonitor init method, applyWindowInsetsDelegate is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "SlcRootView,getAccessibilityNodeProvider: nodeProvider is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "height animator,value object is not number class";
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "width animator,value object is not number class";
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "SlcItemView,getAccessibilityNodeProvider: nodeProvider is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "overflow style dispatchEvent illegalStateException";
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "error converting map to json string";
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return XBizDBService.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "SlcTemplateLoadContext#notifyListeners,listener is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return "onFinalImageSet image is null";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS335S0000000_37(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1876660ypJ() { // from class: X.0ypX
            public final BehaviorSubject<List<Asset>> LIZ;
            public volatile boolean LIZIZ;

            @Override // X.InterfaceC1876660ypJ
            public final Observable<List<Asset>> LIZIZ() {
                Observable<List<Asset>> observableThrottleLatest = this.LIZ.throttleLatest(4L, TimeUnit.SECONDS);
                Intrinsics.checkNotNullExpressionValue(observableThrottleLatest, "throttleLatest(...)");
                return observableThrottleLatest;
            }

            {
                BehaviorSubject<List<Asset>> behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                this.LIZ = behaviorSubjectCreate;
                new ConcurrentHashMap();
                Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create(...)");
            }

            @Override // X.InterfaceC1876660ypJ
            public final void init() {
                if (!this.LIZIZ) {
                    synchronized (C1876800ypX.class) {
                        if (!this.LIZIZ) {
                            this.LIZIZ = true;
                        }
                    }
                }
            }

            @Override // X.InterfaceC1876660ypJ
            public final void LIZ(List<? extends Asset> assetList) {
                Intrinsics.checkNotNullParameter(assetList, "assetList");
                this.LIZ.onNext(assetList);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1905930zaW() { // from class: X.0zaU
            @Override // X.InterfaceC1905930zaW
            public final C1905320zZX LIZ(DitoViewModel viewModel) {
                Integer numLIZIZ;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Object value = null;
                try {
                    DitoDataCenter ditoDataCenter = viewModel.g;
                    if (ditoDataCenter != null) {
                        value = ditoDataCenter.LJJLIL(1, "dito_smart_prefetch_symbol_prop").getValue();
                    }
                    if (value instanceof C1905320zZX) {
                        C1905320zZX c1905320zZX = (C1905320zZX) value;
                        if (c1905320zZX != null && (numLIZIZ = c1905320zZX.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
                            return c1905320zZX;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.con1.awe132", "gchudis2con", "java/lang/Exception", ProfileManager.VERSION);
                }
                C1905320zZX c1905320zZX2 = C02JT.LIZ;
                return C02JT.LIZ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC2262508my() { // from class: X.0zmT
            public final Map<String, Map<String, Boolean>> LIZ;

            {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Boolean bool = Boolean.TRUE;
                linkedHashMap2.put("default", bool);
                linkedHashMap2.put("deliver", bool);
                linkedHashMap2.put("food", bool);
                linkedHashMap2.put("trip", bool);
                linkedHashMap2.put("general", bool);
                linkedHashMap2.put(MiPushMessage.KEY_CONTENT, Boolean.FALSE);
                linkedHashMap.put("poi_detail", linkedHashMap2);
                this.LIZ = linkedHashMap;
            }

            @Override // X.InterfaceC2262508my
            public final boolean LIZIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC2262508my
            public final boolean LIZ(DitoFragment ditoFragment) {
                String strLJIILIIL;
                boolean zBooleanValue;
                Intrinsics.checkNotNullParameter(ditoFragment, "ditoFragment");
                if (Dito.LIZJ().getUseDitoRecyclerViewV2()) {
                    C376201Rl ditoNestedScrollConfig = AwemeDitoSettings.LIZ().getDitoNestedScrollConfig();
                    DitoViewModel ditoViewModel = ditoFragment.cW();
                    boolean z = ditoNestedScrollConfig.LIZ;
                    Map<String, Map<String, Boolean>> config = ditoNestedScrollConfig.LIZIZ;
                    Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                    Intrinsics.checkNotNullParameter(config, "config");
                    if (Intrinsics.areEqual(ditoViewModel.LJIILIIL(), "poi_detail_ng")) {
                        strLJIILIIL = "poi_detail";
                    } else {
                        strLJIILIIL = ditoViewModel.LJIILIIL();
                    }
                    String strLJ = DitoExtUtilsKt.LJ(ditoViewModel);
                    Map map = (Map) ((LinkedHashMap) config).get(strLJIILIIL);
                    if (map != null && strLJ != null) {
                        Boolean bool = (Boolean) map.get(strLJ);
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            Boolean bool2 = (Boolean) map.get("default");
                            if (bool2 != null) {
                                zBooleanValue = bool2.booleanValue();
                            } else {
                                zBooleanValue = z;
                            }
                        }
                    } else {
                        zBooleanValue = ditoNestedScrollConfig.LIZ;
                    }
                    C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("useBodyRecycleView scene:");
                    sb.append(strLJIILIIL);
                    sb.append(",use:");
                    sb.append(zBooleanValue);
                    sb.append(",bizCode:");
                    sb.append(DitoExtUtilsKt.LJ(ditoViewModel));
                    sb.append(",defaultVal:");
                    sb.append(z);
                    sb.append(",sceneConfig:");
                    sb.append(ditoNestedScrollConfig.LIZIZ);
                    c1916670zrq.i("Dito", StringBuilderCache.release(sb));
                    if (zBooleanValue) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1913850znI() { // from class: X.0znB
            @Override // X.InterfaceC1913850znI
            public final View LIZ(View view, String id) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(id, "id");
                if (!(view instanceof AbsDitoBaseLynxView)) {
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        int childCount = viewGroup.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            View childAt = viewGroup.getChildAt(i);
                            if (childAt instanceof AbsDitoBaseLynxView) {
                                view = childAt;
                                break;
                            }
                        }
                        view = null;
                    } else {
                        view = null;
                    }
                }
                AbsDitoBaseLynxView absDitoBaseLynxView = (AbsDitoBaseLynxView) view;
                if (absDitoBaseLynxView == null) {
                    return null;
                }
                return absDitoBaseLynxView.LJJJLZIJ(id);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1916270zrC() { // from class: X.0zc3
            @Override // X.InterfaceC1916270zrC
            public final void LIZ(String name, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(name, "name");
                C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadStatics ");
                sb.append(name);
                sb.append(",params:");
                sb.append(jSONObject);
                c1916670zrq.d("DitoDataTrace", StringBuilderCache.release(sb));
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                C1002310c54.LIZLLL(name, jSONObject);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1912230zkg() { // from class: X.0zmm
            @Override // X.InterfaceC1912230zkg
            public final void LIZ(DitoViewModel ditoViewModel, Throwable th, C1913510zmk c1913510zmk) {
                Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                if (th instanceof UndeliverableException) {
                    th = th.getCause();
                }
                if (th != null && !(th instanceof NoResponseDitoPageException) && !Intrinsics.areEqual(c1913510zmk.LIZ, API_REQUEST_ERROR.LIZ) && !Intrinsics.areEqual(c1913510zmk.LIZ, API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR.LIZ) && !Intrinsics.areEqual(c1913510zmk.LIZ, API_REQUEST_CLIENT_ERROR.LIZ) && !Intrinsics.areEqual(c1913510zmk.LIZ, API_REQUEST_SERVER_ERROR.LIZ) && !Intrinsics.areEqual(c1913510zmk.LIZ, API_REQUEST_OTHER_ERROR.LIZ) && !Intrinsics.areEqual(c1913510zmk.LIZ, API_REQUEST_NETWORK_ERROR.LIZ) && !(th instanceof DitoNetworkException)) {
                    boolean z = th instanceof DitoWarnThrowable;
                }
            }

            @Override // X.InterfaceC1912230zkg
            public final Throwable LIZIZ(DitoViewModel ditoViewModel, InterfaceC1913570zmq type, Map params, Throwable th) {
                boolean z;
                ConcurrentHashMap<String, String> concurrentHashMap;
                String str;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(params, "params");
                if (th != null && (type instanceof API_REQUEST_ERROR)) {
                    ConcurrentHashMap<String, String> concurrentHashMap2 = null;
                    if (ditoViewModel != null) {
                        concurrentHashMap2 = ditoViewModel.D;
                    }
                    if (concurrentHashMap2 != null && (concurrentHashMap2.containsKey("bdturing-verify") || concurrentHashMap2.containsKey("x-vc-bdturing-parameters"))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    params.put("risk_control", C1007370cDE.LIZLLL(Boolean.valueOf(z)));
                    if (ditoViewModel != null && (concurrentHashMap = ditoViewModel.D) != null && (str = concurrentHashMap.get("x-tt-logid")) != null) {
                        params.put("x-tt-logid", str);
                    }
                    if (th instanceof CronetIOException) {
                        CronetIOException cronetIOException = (CronetIOException) th;
                        int statusCode = cronetIOException.getStatusCode();
                        if (400 <= statusCode) {
                            if (statusCode < 500) {
                                return new NetworkClientErrorThrowable(cronetIOException.getStatusCode(), cronetIOException.getMessage(), API_REQUEST_CLIENT_ERROR.LIZ);
                            }
                            if (statusCode < 600) {
                                return new NetworkServerErrorThrowable(cronetIOException.getStatusCode(), cronetIOException.getMessage(), API_REQUEST_SERVER_ERROR.LIZ);
                            }
                        }
                        return new NetworkErrorException(cronetIOException.getStatusCode(), cronetIOException.getMessage(), API_REQUEST_NETWORK_ERROR.LIZ);
                    }
                    if (th instanceof HttpResponseException) {
                        HttpResponseException httpResponseException = (HttpResponseException) th;
                        int statusCode2 = httpResponseException.getStatusCode();
                        if (400 <= statusCode2) {
                            if (statusCode2 < 500) {
                                return new NetworkClientErrorThrowable(httpResponseException.getStatusCode(), httpResponseException.getMessage(), API_REQUEST_CLIENT_ERROR.LIZ);
                            }
                            if (statusCode2 < 600) {
                                return new NetworkServerErrorThrowable(httpResponseException.getStatusCode(), httpResponseException.getMessage(), API_REQUEST_SERVER_ERROR.LIZ);
                            }
                        }
                        return new NetworkErrorException(httpResponseException.getStatusCode(), httpResponseException.getMessage(), API_REQUEST_NETWORK_ERROR.LIZ);
                    }
                    if (th instanceof ApiServerException) {
                        ApiException apiException = (ApiException) th;
                        return new NetworkServerErrorThrowable(apiException.getErrorCode(), apiException.getMessage(), API_REQUEST_SERVER_ERROR.LIZ);
                    }
                    if (th instanceof NetworkNotAvailabeException) {
                        return new NetworkNotAvailableException(th.getMessage(), API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR.LIZ);
                    }
                    return new NetworkUndefineErrorException(th.getMessage(), API_REQUEST_OTHER_ERROR.LIZ);
                }
                return th;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1909750zgg() { // from class: X.0zgy
            @Override // X.InterfaceC1909750zgg
            public final boolean LIZIZ(DitoViewModel viewModel) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return C1909920zgx.LIZ.LIZIZ(viewModel);
            }

            @Override // X.InterfaceC1909750zgg
            public final void LIZ(DitoViewModel ditoViewModel, C1910320zhb ditoTreeNode) {
                DitoNode ditoNode;
                Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                Intrinsics.checkNotNullParameter(ditoTreeNode, "ditoTreeNode");
                if (Intrinsics.areEqual(ditoViewModel.d, "goods_detail_page") && (ditoNode = ditoTreeNode.LIZ) != null) {
                    Map<String, String> template = ditoNode.getTemplate();
                    if (template != null && template.containsKey("priority")) {
                        return;
                    }
                    Map<String, String> template2 = ditoNode.getTemplate();
                    if (template2 == null) {
                        template2 = MapsKt__MapsKt.emptyMap();
                    }
                    ditoNode.setTemplate(MapsKt__MapsKt.plus(template2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("priority", String.valueOf(LynxViewPriorityLoaderOld.LJIILLIIL)))));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1915970zqi() { // from class: X.0znF
            @Override // X.InterfaceC1915970zqi
            public final void LIZ() {
            }

            @Override // X.InterfaceC1915970zqi
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1915970zqi
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1915970zqi
            public final PerformanceGatherStage LIZLLL() {
                return PerformanceGatherStage.FMP;
            }

            @Override // X.InterfaceC1915970zqi
            public final void LJ() {
            }

            @Override // X.InterfaceC1915970zqi
            public final PerformanceGatherStage LJFF() {
                return PerformanceGatherStage.FMP;
            }

            @Override // X.InterfaceC1915970zqi
            public final boolean enable() {
                double ditoPerformanceChainTeaRate = AwemeDitoSettings.LIZ().getDitoPerformanceChainTeaRate();
                if (ditoPerformanceChainTeaRate > 0.0d && Math.random() <= ditoPerformanceChainTeaRate && ((Boolean) DitoPerformanceSwitch.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1915970zqi
            public final void LLLLZ(Map traceDataMap, DitoViewModel ditoViewModel) {
                InterfaceC1913830znG interfaceC1913830znG;
                Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                Intrinsics.checkNotNullParameter(traceDataMap, "traceDataMap");
                ActivityResultCaller activityResultCaller = ditoViewModel.a;
                if ((activityResultCaller instanceof InterfaceC1913830znG) && (interfaceC1913830znG = (InterfaceC1913830znG) activityResultCaller) != null) {
                    interfaceC1913830znG.LLLLZ(traceDataMap, ditoViewModel);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1915970zqi
            public final void LLLLZI(BaseDitoView<?> baseDitoView, C1916030zqo ditoComponentTimingInfo) {
                InterfaceC1913240zmJ interfaceC1913240zmJ;
                Intrinsics.checkNotNullParameter(ditoComponentTimingInfo, "ditoComponentTimingInfo");
                if ((baseDitoView instanceof InterfaceC1913240zmJ) && (interfaceC1913240zmJ = (InterfaceC1913240zmJ) baseDitoView) != null) {
                    interfaceC1913240zmJ.LJJI(ditoComponentTimingInfo);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new AwemeDitoSettingsProvider();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1911280zj9() { // from class: X.0zj5
            @Override // X.InterfaceC1911280zj9
            public final boolean LIZ() {
                if (ABManager.getInstance().getIntValue(true, "dito_top_model_optimization_exp", 31744, 0) == 1) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1912440zl1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1910360zhf() { // from class: X.0zk8
            public final InterfaceC1911900zk9 LIZ = new InterfaceC1911900zk9() { // from class: X.0zk7
                public final boolean LIZ;

                {
                    Dito dito = Dito.LIZ;
                    this.LIZ = Dito.LIZJ().getDitoMergeDataWhenEmpty();
                }

                @Override // X.InterfaceC1911900zk9
                public final void LIZ(DitoNode ditoNode, DitoNode newNode) {
                    C1279410jI0 data;
                    JsonObject jsonObject;
                    C1279410jI0 data2;
                    JsonObject jsonObject2;
                    JsonObject jsonObject3;
                    C1912510zl8 config;
                    C1279410jI0 data3;
                    JsonObject jsonObject4;
                    Intrinsics.checkNotNullParameter(newNode, "newNode");
                    if (ditoNode != null && (data3 = ditoNode.getData()) != null && (jsonObject4 = data3.LIZ) != null && jsonObject4.size() == 0) {
                        return;
                    }
                    C1279410jI0 data4 = newNode.getData();
                    if ((data4 == null || (jsonObject3 = data4.LIZ) == null || jsonObject3.size() != 0 || (((config = newNode.getConfig()) != null && config.LIZLLL()) || this.LIZ)) && ditoNode != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (data2 = newNode.getData()) != null && (jsonObject2 = data2.LIZ) != null) {
                        Set<String> setKeySet = jsonObject.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                        for (String str : setKeySet) {
                            if (!jsonObject2.has(str)) {
                                jsonObject2.add(str, jsonObject.get(str));
                            }
                        }
                    }
                }
            };

            @Override // X.InterfaceC1910360zhf
            public final InterfaceC1911900zk9 LIZIZ(DitoNode newNode) {
                Intrinsics.checkNotNullParameter(newNode, "newNode");
                return this.LIZ;
            }

            @Override // X.InterfaceC1910360zhf
            public final void LIZ(DitoNode ditoNode, DitoNode newNode, InterfaceC1911900zk9 strategy) {
                Intrinsics.checkNotNullParameter(newNode, "newNode");
                Intrinsics.checkNotNullParameter(strategy, "strategy");
                strategy.LIZ(ditoNode, newNode);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new DitoSettings();
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return AwemeDitoSettings.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new DitoSpiComponentManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new DitoSettings();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C802890VUu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C802890VUu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ClassroomHostNetwork();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ECImageLoadConfig(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return HostServiceUtilsKt.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1910570zi0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1910370zhg() { // from class: X.0zjz
            public final InterfaceC1911820zk1 LIZ = new InterfaceC1911820zk1() { // from class: X.0zk0
                public final boolean LIZ;

                {
                    com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
                    this.LIZ = C1912680zlP.LJIIJ().getDitoMergeDataWhenEmpty();
                }

                @Override // X.InterfaceC1911820zk1
                public final void LIZ(com.bytedance.locallife.dito.data.DitoNode ditoNode, com.bytedance.locallife.dito.data.DitoNode newNode) {
                    C1279420jI1 data;
                    JsonObject jsonObject;
                    C1279420jI1 data2;
                    JsonObject jsonObject2;
                    JsonObject jsonObject3;
                    C1912520zl9 config;
                    C1279420jI1 data3;
                    JsonObject jsonObject4;
                    Intrinsics.checkNotNullParameter(newNode, "newNode");
                    if (ditoNode != null && (data3 = ditoNode.getData()) != null && (jsonObject4 = data3.LIZ) != null && jsonObject4.size() == 0) {
                        return;
                    }
                    C1279420jI1 data4 = newNode.getData();
                    if ((data4 == null || (jsonObject3 = data4.LIZ) == null || jsonObject3.size() != 0 || (((config = newNode.getConfig()) != null && config.LIZLLL()) || this.LIZ)) && ditoNode != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (data2 = newNode.getData()) != null && (jsonObject2 = data2.LIZ) != null) {
                        Set<String> setKeySet = jsonObject.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "oldData.keySet()");
                        for (String str : setKeySet) {
                            if (!jsonObject2.has(str)) {
                                jsonObject2.add(str, jsonObject.get(str));
                            }
                        }
                    }
                }
            };

            @Override // X.InterfaceC1910370zhg
            public final InterfaceC1911820zk1 LIZ(com.bytedance.locallife.dito.data.DitoNode newNode) {
                Intrinsics.checkNotNullParameter(newNode, "newNode");
                return this.LIZ;
            }

            @Override // X.InterfaceC1910370zhg
            public final void LIZIZ(com.bytedance.locallife.dito.data.DitoNode ditoNode, com.bytedance.locallife.dito.data.DitoNode newNode, InterfaceC1911820zk1 strategy) {
                Intrinsics.checkNotNullParameter(newNode, "newNode");
                Intrinsics.checkNotNullParameter(strategy, "strategy");
                strategy.LIZ(ditoNode, newNode);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new com.bytedance.locallife.dito.host.settings.DitoSettings();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1913330zmS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new com.bytedance.locallife.dito.provider.DitoSpiComponentManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new InterfaceC1914350zo6() { // from class: X.0zq4
            @Override // X.InterfaceC1914350zo6
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1914350zo6
            public final void getFmpDebugView() {
                IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
                if (iPoiDebugService != null) {
                    iPoiDebugService.getFmpDebugView();
                }
            }

            @Override // X.InterfaceC1914350zo6
            public final boolean shouldShowLynxTag() {
                IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
                if (iPoiDebugService == null || !iPoiDebugService.shouldShowLynxTag()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1914350zo6
            public final void LIZLLL(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ((IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class)).getMobConflictWarningView(context);
            }

            @Override // X.InterfaceC1914350zo6
            public final void LIZIZ(String str, Function1<? super Boolean, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
                if (iPoiDebugService != null) {
                    iPoiDebugService.checkBizCodeInvalid(str, callback);
                }
            }

            @Override // X.InterfaceC1914350zo6
            public final void LJ(Object ditoPage, String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
                ((IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class)).storeLatestGoodsDetailRspInfo(schema, ditoPage);
            }

            @Override // X.InterfaceC1914350zo6
            public final void LIZ(Function0 nextStart, Function0 currentEnd, Function1 dataProcessing) {
                Intrinsics.checkNotNullParameter(nextStart, "nextStart");
                Intrinsics.checkNotNullParameter(currentEnd, "currentEnd");
                Intrinsics.checkNotNullParameter(dataProcessing, "dataProcessing");
                IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
                if (iPoiDebugService != null) {
                    iPoiDebugService.replayFromAny(3, "直播货架", nextStart, currentEnd, dataProcessing);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new PageStackLifecycle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1870410yfE(100L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return TempoGlobalProps.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Object() { // from class: X.0ynJ
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1877260yqH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1877260yqH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1877260yqH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1877260yqH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1882030yxy(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1877260yqH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1877260yqH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("share_command_v2", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("share_command_v2", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new float[8];
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new RenamedLruCache(4096);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return ScreenUtils.getScreenSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return C1257550iik.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Keva.getRepo("fresco_image_load");
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return ApplicationHolder.getApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ILargeTransactionService() { // from class: X.0zOP
            @Override // com.ss.android.ugc.aweme.services.external.ability.ILargeTransactionService
            public final void clearPreviousDiskBundle() {
                if (EnableLargeTransaction.LIZ()) {
                    LargeTransaction.LIZ.getClass();
                    LargeTransaction.LJII.execute(new Runnable() { // from class: X.0zOO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            KevaDiskCache kevaDiskCache = LargeTransaction.LJFF;
                            Map<String, ?> all = kevaDiskCache.LIZJ().getAll();
                            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                            for (Map.Entry<String, ?> entry : all.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                Keva kevaLIZJ = kevaDiskCache.LIZJ();
                                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
                                kevaLIZJ.storeInt(key, ((Integer) value).intValue() + 1);
                            }
                            KevaDiskCache kevaDiskCache2 = LargeTransaction.LJFF;
                            Map<String, ?> all2 = kevaDiskCache2.LIZJ().getAll();
                            Intrinsics.checkNotNullExpressionValue(all2, "getAll(...)");
                            for (Map.Entry<String, ?> entry2 : all2.entrySet()) {
                                String key2 = entry2.getKey();
                                Object value2 = entry2.getValue();
                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Int");
                                if (((Integer) value2).intValue() > 2) {
                                    Intrinsics.checkNotNull(key2);
                                    kevaDiskCache2.LIZIZ(key2);
                                }
                            }
                            Map<String, ?> all3 = ((Keva) kevaDiskCache2.LIZJ.getValue()).getAll();
                            Intrinsics.checkNotNullExpressionValue(all3, "getAll(...)");
                            for (Map.Entry<String, ?> entry3 : all3.entrySet()) {
                                String key3 = entry3.getKey();
                                Object value3 = entry3.getValue();
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Long");
                                if (timeUnit.toHours(jUptimeMillis - ((Long) value3).longValue()) > 2) {
                                    C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("LargeTransaction clear disk uuid: ");
                                    sb.append(key3);
                                    sb.append(" by time");
                                    ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
                                    Intrinsics.checkNotNull(key3);
                                    kevaDiskCache2.LIZIZ(key3);
                                } else {
                                    C1898460zOT c1898460zOT2 = C1898460zOT.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("LargeTransaction skip clear disk uuid: ");
                                    sb2.append(key3);
                                    sb2.append(" by time because time is not enough");
                                    ToolsLogUtil.i(c1898460zOT2, StringBuilderCache.release(sb2));
                                }
                            }
                        }
                    });
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("recent_delete", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return ECSettingKeys.getECOM_CLOUD_FEATURE_CENTER_CONFIG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1868110ybW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return C1886800z5f.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return C1886800z5f.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1897750zNK(true, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Object() { // from class: X.0zOD
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Object() { // from class: X.0zNz
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ChapterPlayerContainerScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Object() { // from class: X.0zOE
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new RecommendFrameUploadServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return C1886800z5f.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new NoOpBitmapReleaser();
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Keva.getRepo("device_display_push_count");
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new DownloadTemplateNodeTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C0REJ() { // from class: X.0ynx
            @Override // X.C0REJ, X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                Object obj;
                Object next;
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                super.LIZJ(args, nodeCallback);
                Iterator<T> it = args.LIZ.iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof C1875890yo4) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof C1875890yo4) {
                    obj = next;
                }
                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(obj, false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Keva.getRepo("User_Music_Beat_State");
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("User_Music_Beat_State", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1875260yn3((FeatureExtractorConfig) null, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return EditPageSupportSlideGenericTemplateRightDefaultName.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new SlcExprCacheManager(1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
        iLASDKImpl.getClass();
        return iLASDKImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
        iLASDKImpl.getClass();
        return iLASDKImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new TaskManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Trigger(new C1882320yyR());
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(AwemeDitoSettings.LIZ().getDitoOnlineLogLevel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(AwemeDitoSettings.LIZ().getDitoOnlineLogOpen());
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(AwemeDitoSettings.LIZ().getDitoReportDitoEventToSlardar());
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ECImageMultiSizeReuseOpt.LIZ.getClass();
        return Boolean.valueOf(ECImageMultiSizeReuseOpt.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Dito dito = Dito.LIZ;
        return (InterfaceC1910360zhf) Dito.LIZ().LIZ(InterfaceC1910360zhf.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C1905290zZU.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Dito dito = Dito.LIZ;
        return Boolean.valueOf(Dito.LIZJ().getFixNestedClickError());
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJJLL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJJIII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJIJI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJIIIIZZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.getContext();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJIILLIIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJIIZILJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJJLIIIJILLIZJL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJLI();
        }
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJJLIIIJLJLI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJJIJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJIILJJIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            return iLightenConfigOutServiceLIZ.LJII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJLIL();
            return new InterfaceC1890590zBm() { // from class: X.0zDT
                @Override // X.InterfaceC1890590zBm
                public final void LIZ(boolean z, JSONObject jSONObject) throws JSONException {
                    boolean z2;
                    C1892150zEI c1892150zEI;
                    int iOptInt;
                    C1893840zH1.LIZJ(jSONObject, z);
                    boolean z3 = false;
                    if (!MonitorUtils.getLogTypeSwitch("image_monitor_v2")) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        if (!z && (40 == (iOptInt = jSONObject.optInt("err_code")) || 41 == iOptInt)) {
                            return;
                        }
                        try {
                            c1892150zEI = (C1892150zEI) ABManager.getInstance().getValue(true, "image_crop_config_v3", 31744, C1892150zEI.class);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.LightenConfigService$getImageMonitorListener$1", "oimloa2", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            c1892150zEI = null;
                        }
                        if (c1892150zEI != null) {
                            z3 = true;
                        }
                        try {
                            jSONObject.put("url_convert", z3);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.LightenConfigService$getImageMonitorListener$1", "oimloa2", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        TerminalMonitor.monitorCommonLog("image_monitor_v2", jSONObject);
                        FrescoTeaManager.LIZ(jSONObject);
                    }
                }
            };
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJIJIIJI();
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJLIIIJ();
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJLIIIJJIZ();
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJLIIIL();
        }
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LIZLLL();
            return new InterfaceC1890620zBp() { // from class: X.0zDm
                @Override // X.InterfaceC1890620zBp
                public final void loadLibrary(String str) {
                    Librarian.LIZLLL(str);
                }
            };
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJLIIIJL();
        }
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(HostServiceUtilsKt.LJIJJ().LIZ("goods_detail_image_opt", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(DitoCommonSettings.LIZ().getDitoOnlineLogLevel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(DitoCommonSettings.LIZ().getDitoOnlineLogOpen());
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C1905280zZT.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(DitoCommonSettings.LIZ().getDitoReportDitoEventToSlardar());
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(DitoCommonSettings.LIZ().getDitoFixStickSpaceView());
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
        return (InterfaceC1910370zhg) com.bytedance.locallife.dito.Dito.LIZ().LIZ(InterfaceC1910370zhg.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
        return Boolean.valueOf(C1912680zlP.LJIIJ().getFixNestedClickError());
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C1871120ygN c1871120ygN = new C1871120ygN(null, true, 1);
        boolean z = TempoPreloadHelper.LIZ;
        TempoPreloadHelper.LIZIZ = true;
        return c1871120ygN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        HostServiceUtilsKt.LJJJIL().LIZJ();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        HostServiceUtilsKt.LJIIZILJ().LJIIJ();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C1905280zZT.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C1905280zZT.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C16PK.LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(HostServiceUtilsKt.LJIJJ().LIZ("homed_poi_live_window_delay", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(HostServiceUtilsKt.LJIJJ().LIZ("homed_poi_enable_live_window", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(HostServiceUtilsKt.LJIJJ().LIZ("poi_lynx_preload_optimize_experiment", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (String) HostServiceUtilsKt.LJIJJ().LIZJ("poi_tempo2_json_config", String.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(HostServiceUtilsKt.LJIJJ().LIZ("poi_lynx_preload_cache_data", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (C345801Ft) HostServiceUtilsKt.LJJJJLI().LIZ(C345801Ft.class, null, "poi_card_perf_info_event_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return C1870220yev.LIZLLL().LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Supplier) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIIZI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIJIIJI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Supplier) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJJI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Long) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LIZJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Bitmap.Config) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LIZLLL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Supplier) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJFF;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (InterfaceC1890420zBV) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (CacheKeyFactory) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJII;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Context) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJJJI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (HashMap) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIJIIJIL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIIIIZZ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIJLIJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJJJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIZ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIIJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Supplier) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIIJJI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (ExecutorSupplier) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIIIZ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (InterfaceC1888980z9B) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIJJLI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Integer) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIIL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (InterfaceC1889190z9W) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIILIIL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (InterfaceC1886110z4Y) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIIJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (ImageDecoderConfig) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIIJZLJL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (ImagePipelineExperiments) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIILJJIL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (InterfaceC1888400z8F) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIILL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Integer) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIILLIIL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Supplier) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIIZ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIIZILJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (DiskCacheConfig) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIJI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Integer) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (InterfaceC1889020z9F) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIJJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (NetworkFetcher) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJIL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (PlatformBitmapFactory) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (C1889540zA5) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Supplier) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (InterfaceC1887790z7G) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIFFI;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Set) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJII;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJJIL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIJ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIII;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (DiskCacheConfig) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJJJIZL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIJIL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        Lazy lazy = DefaultImagepipelineConfig.LJJIJL;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        return (Boolean) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LIZLLL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJJI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIJL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LIZJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIIZI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.getContext();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIIZILJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIJIIJI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIIIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIJIIJIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIIJJI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJJJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIILIIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LIZIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIIJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIFFI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            iImagePipelineOutServiceLJJJJI.LJIIIIZZ();
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIJJLI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            iImagePipelineOutServiceLJJJJI.LJJJIL();
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            iImagePipelineOutServiceLJJJJI.LJJIIZ();
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIJLIJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIIJZLJL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIJI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            iImagePipelineOutServiceLJJJJI.LJJIJ();
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIILLIIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIJJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIILL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIIJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJFF();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJJIJIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IImagePipelineOutService iImagePipelineOutServiceLJJJJI = ImagePipelineOutService.LJJJJI();
        if (iImagePipelineOutServiceLJJJJI != null) {
            return iImagePipelineOutServiceLJJJJI.LJIILJJIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if ((ImageOptAB.LIZ & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if ((ImageOptAB.LIZ & 4) == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if ((ImageOptAB.LIZ & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if ((ImageThreadAB.LIZ() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new DefaultDateTimeFilter(CollectionsKt__CollectionsJVMKt.listOf(C1879350yte.LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return DeletedCacheRecordManager.Companion.createInstance("image_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("auto_recommend_panel_show_gif_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (EnterpriseMessageCardApi) C1039903vG.LIZ(EnterpriseMessageCardApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (EnterpriseMessageCardApi) C1039903vG.LIZ(EnterpriseMessageCardApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (EnterpriseMessageCardApi) C1039903vG.LIZ(EnterpriseMessageCardApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return AFLambdaS395S0000000_37.get$arr$(65);
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return AFLambdaS395S0000000_37.get$arr$(66);
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return AFLambdaS395S0000000_37.get$arr$(67);
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return AFLambdaS395S0000000_37.get$arr$(68);
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_clean_sd_fresco_cache", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (CloudFeatureCenterAPI) ECNetworkService.INSTANCE.create("https://client-ai.ecombdapi.com", CloudFeatureCenterAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1882410yya(AFLambdaS395S0000000_37.get$arr$(80));
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1882410yya(AFLambdaS395S0000000_37.get$arr$(81));
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1882410yya(AFLambdaS395S0000000_37.get$arr$(82));
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1882410yya(AFLambdaS395S0000000_37.get$arr$(83));
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1882410yya(AFLambdaS395S0000000_37.get$arr$(84));
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1882410yya(AFLambdaS395S0000000_37.get$arr$(85));
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_multi_photo_c300_feature_force", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_multi_photo_clip128_feature_force", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_slidebar_multi_c300_feature", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_slidebar_multi_c300_feature_force", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Set<DeferredReleaser.Releasable> set = AsyncDeferredReleaser.LIZ;
        AsyncDeferredReleaser.LIZIZ.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_slidebar_multi_clip128_feature", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_slidebar_single_pic_c300_feature", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_slidebar_single_pic_c300_feature_force", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_slidebar_single_video_c300_feature", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_slidebar_single_video_clip128_feature", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (MaterialBindingNetApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), MaterialBindingNetApi.class, 1601, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        appGenericTemplateService.LJJIJL();
        return appGenericTemplateService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("camera_position_config_request_cache_count_setting", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1897830zNS(ChapterDetailEditScene.EditType.CHAPTER_DETAIL, 14, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new XBizMessageProcessor(new XBizMessenger());
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return ABManager.getInstance().getStringValue(true, "edit_page_support_recommend_name_for_one_click_film", 31744, "one_click_filming");
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        appGenericTemplateService.LJJIJL();
        return appGenericTemplateService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (CameraPositionTagRpcApi.Api) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), CameraPositionTagRpcApi.Api.class, 1114, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C0TRM.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C0TRM.LJIJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (MusicApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), MusicApi.class, 1107, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C1905290zZU.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C1905290zZU.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(C16PJ.LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return DeletedCacheRecordManager.Companion.createInstance("video_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        FeatureAnalysisManager featureAnalysisManager = FeatureAnalysisManager.LIZ;
        return FeatureAnalysisManager.LJ("common.tarot.image.feature");
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        FeatureAnalysisManager featureAnalysisManager = FeatureAnalysisManager.LIZ;
        return FeatureAnalysisManager.LJ("common.tarot.video.feature");
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return ABManager.getInstance().getStringValue(true, "tools_generic_template_right_default_name", 31744, "mix_sort");
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return ABManager.getInstance().getStringValue(true, "tools_album_auto_film_panel_name", 31744, "material_click_filming");
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (ReadTextApi.Api) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", ReadTextApi.Api.class, 1103, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Lazy lazy = GlobalExprParseContext.LIZ;
        return new SlcExprContext((SlcExprCacheManager) GlobalExprParseContext.LIZ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ECLogService.INSTANCE.tag("CardTopAnimationView").d("onStart");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("ug_privacy_security_opt", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new FileInputStream(new File(""));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (Trigger) Trigger.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ECImageMainHandlerOpt.LIZ.getClass();
        return Boolean.valueOf(((Boolean) ECImageMainHandlerOpt.LIZLLL.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return CollectionsKt__CollectionsKt.mutableListOf(DitoSpiComponentManager.LJ.getValue().LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dito_performance_chain_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iIntValue;
        Integer numLIZIZ;
        C404340FmX c404340FmXLIZJ = ECImageMultiSizeReuseOpt.LIZ.LIZJ();
        if (c404340FmXLIZJ != null && (numLIZIZ = c404340FmXLIZJ.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 512;
        }
        return new ECImageMultiSizeReuseOpt.InnerLruCache(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Dito dito = Dito.LIZ;
        ChunkHandler chunkHandler = (ChunkHandler) Dito.LIZ().LIZ(ChunkHandler.class);
        if (chunkHandler == null) {
            return C1913810znE.LIZIZ;
        }
        return chunkHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(Intrinsics.areEqual(((LinkedHashMap) C1868230ybi.LIZ).get("precall_in_native"), Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ImageExperiments.LIZ.getClass();
        return new LruCache(((Number) ImageExperiments.LJIILL.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "life_poi_fmp_windowcallback_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zIsAnimatedHeifIndividualCacheEnabled;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zIsAnimatedHeifIndividualCacheEnabled = iLightenConfigOutServiceLIZ.isAnimatedHeifIndividualCacheEnabled();
        } else {
            zIsAnimatedHeifIndividualCacheEnabled = false;
        }
        return Boolean.valueOf(zIsAnimatedHeifIndividualCacheEnabled);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJIFFI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJIFFI = iLightenConfigOutServiceLIZ.LJJIFFI();
        } else {
            zLJJIFFI = false;
        }
        return Boolean.valueOf(zLJJIFFI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        long jLJJJLZIJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            jLJJJLZIJ = iLightenConfigOutServiceLIZ.LJJJLZIJ();
        } else {
            jLJJJLZIJ = 0;
        }
        return Long.valueOf(jLJJJLZIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        long jLIZJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            jLIZJ = iLightenConfigOutServiceLIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        return Long.valueOf(jLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJIILIIL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJIILIIL = iLightenConfigOutServiceLIZ.LJIILIIL();
        } else {
            zLJIILIIL = false;
        }
        return Boolean.valueOf(zLJIILIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJLIIIIJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJLIIIIJ = iLightenConfigOutServiceLIZ.LJJLIIIIJ();
        } else {
            zLJJLIIIIJ = true;
        }
        return Boolean.valueOf(zLJJLIIIIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJIILL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJIILL = iLightenConfigOutServiceLIZ.LJIILL();
        } else {
            zLJIILL = false;
        }
        return Boolean.valueOf(zLJIILL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJJJLI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJJJLI = iLightenConfigOutServiceLIZ.LJJJJLI();
        } else {
            zLJJJJLI = false;
        }
        return Boolean.valueOf(zLJJJJLI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJJLJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJJLJ = iLightenConfigOutServiceLIZ.LJJLJ();
        } else {
            iLJJLJ = 0;
        }
        return Integer.valueOf(iLJJLJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int i;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJJLIIL();
            i = 5;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJJZ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJJZ = iLightenConfigOutServiceLIZ.LJJJZ();
        } else {
            zLJJJZ = false;
        }
        return Boolean.valueOf(zLJJJZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJII;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJII = iLightenConfigOutServiceLIZ.LJJII();
        } else {
            zLJJII = false;
        }
        return Boolean.valueOf(zLJJII);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        float fLJJJJL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            fLJJJJL = iLightenConfigOutServiceLIZ.LJJJJL();
        } else {
            fLJJJJL = 0.1f;
        }
        return Float.valueOf(fLJJJJL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJLIIIJLLLLLLLZ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJLIIIJLLLLLLLZ = iLightenConfigOutServiceLIZ.LJJLIIIJLLLLLLLZ();
        } else {
            zLJJLIIIJLLLLLLLZ = true;
        }
        return Boolean.valueOf(zLJJLIIIJLLLLLLLZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJFF;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJFF = iLightenConfigOutServiceLIZ.LJFF();
        } else {
            zLJFF = false;
        }
        return Boolean.valueOf(zLJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJLIIL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJLIIL = iLightenConfigOutServiceLIZ.LJLIIL();
        } else {
            zLJLIIL = false;
        }
        return Boolean.valueOf(zLJLIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJJ = iLightenConfigOutServiceLIZ.LJJJ();
        } else {
            zLJJJ = false;
        }
        return Boolean.valueOf(zLJJJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJIIJ();
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJJJLL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJJJLL = iLightenConfigOutServiceLIZ.LJJJJLL();
        } else {
            zLJJJJLL = false;
        }
        return Boolean.valueOf(zLJJJJLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJZZIII();
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJJJZ();
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJIL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJIL = iLightenConfigOutServiceLIZ.LJJIL();
        } else {
            zLJJIL = false;
        }
        return Boolean.valueOf(zLJJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJIJL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJIJL = iLightenConfigOutServiceLIZ.LJJIJL();
        } else {
            zLJJIJL = false;
        }
        return Boolean.valueOf(zLJJIJL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJLIIIJJI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJLIIIJJI = iLightenConfigOutServiceLIZ.LJJLIIIJJI();
        } else {
            zLJJLIIIJJI = true;
        }
        return Boolean.valueOf(zLJJLIIIJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJJJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJJJ = iLightenConfigOutServiceLIZ.LJJJJ();
        } else {
            zLJJJJ = true;
        }
        return Boolean.valueOf(zLJJJJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJJJZI();
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJIIJZLJL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJIIJZLJL = iLightenConfigOutServiceLIZ.LJJIIJZLJL();
        } else {
            zLJJIIJZLJL = false;
        }
        return Boolean.valueOf(zLJJIIJZLJL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJIZ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJIZ = iLightenConfigOutServiceLIZ.LJJIZ();
        } else {
            zLJJIZ = false;
        }
        return Boolean.valueOf(zLJJIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJIIIZ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJIIIZ = iLightenConfigOutServiceLIZ.LJIIIZ();
        } else {
            iLJIIIZ = 0;
        }
        return Integer.valueOf(iLJIIIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJLIIJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJLIIJ = iLightenConfigOutServiceLIZ.LJJLIIJ();
        } else {
            zLJJLIIJ = false;
        }
        return Boolean.valueOf(zLJJLIIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJI = iLightenConfigOutServiceLIZ.LJJI();
        } else {
            zLJJI = false;
        }
        return Boolean.valueOf(zLJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJJIJIIJIL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJJIJIIJIL = iLightenConfigOutServiceLIZ.LJJIJIIJIL();
        } else {
            iLJJIJIIJIL = 0;
        }
        return Integer.valueOf(iLJJIJIIJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJJIJLIJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJJIJLIJ = iLightenConfigOutServiceLIZ.LJJIJLIJ();
        } else {
            iLJJIJLIJ = 0;
        }
        return Integer.valueOf(iLJJIJLIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJIJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJIJ = iLightenConfigOutServiceLIZ.LJIJ();
        } else {
            iLJIJ = 0;
        }
        return Integer.valueOf(iLJIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJIJIL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJIJIL = iLightenConfigOutServiceLIZ.LJJIJIL();
        } else {
            zLJJIJIL = false;
        }
        return Boolean.valueOf(zLJJIJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJJIL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJJIL = iLightenConfigOutServiceLIZ.LJJJIL();
        } else {
            zLJJJIL = false;
        }
        return Boolean.valueOf(zLJJJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        long jLJIJJLI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            jLJIJJLI = iLightenConfigOutServiceLIZ.LJIJJLI();
        } else {
            jLJIJJLI = 0;
        }
        return Long.valueOf(jLJIJJLI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        long jLJJJJJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            jLJJJJJ = iLightenConfigOutServiceLIZ.LJJJJJ();
        } else {
            jLJJJJJ = 0;
        }
        return Long.valueOf(jLJJJJJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJIIJJI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJIIJJI = iLightenConfigOutServiceLIZ.LJIIJJI();
        } else {
            iLJIIJJI = -1;
        }
        return Integer.valueOf(iLJIIJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        long jLJIIL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            jLJIIL = iLightenConfigOutServiceLIZ.LJIIL();
        } else {
            jLJIIL = 0;
        }
        return Long.valueOf(jLJIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        long jLJJIIZI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            jLJJIIZI = iLightenConfigOutServiceLIZ.LJJIIZI();
        } else {
            jLJJIIZI = 0;
        }
        return Long.valueOf(jLJJIIZI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJJJJIZL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJJJJIZL = iLightenConfigOutServiceLIZ.LJJJJIZL();
        } else {
            iLJJJJIZL = 0;
        }
        return Integer.valueOf(iLJJJJIZL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJJLL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJJLL = iLightenConfigOutServiceLIZ.LJJJLL();
        } else {
            zLJJJLL = false;
        }
        return Boolean.valueOf(zLJJJLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJ = iLightenConfigOutServiceLIZ.LJ();
        } else {
            iLJ = 0;
        }
        return Integer.valueOf(iLJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJJJJL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJJJJL = iLightenConfigOutServiceLIZ.LJJJJJL();
        } else {
            zLJJJJJL = false;
        }
        return Boolean.valueOf(zLJJJJJL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int i;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJL();
            i = 1;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJJL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJJL = iLightenConfigOutServiceLIZ.LJJL();
        } else {
            iLJJL = 0;
        }
        return Integer.valueOf(iLJJL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJJJI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJJJI = iLightenConfigOutServiceLIZ.LJJJI();
        } else {
            iLJJJI = 0;
        }
        return Integer.valueOf(iLJJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJJZZI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJJZZI = iLightenConfigOutServiceLIZ.LJJZZI();
        } else {
            iLJJZZI = 0;
        }
        return Integer.valueOf(iLJJZZI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJLI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJLI = iLightenConfigOutServiceLIZ.LJLI();
        } else {
            zLJLI = false;
        }
        return Boolean.valueOf(zLJLI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJIIJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJIIJ = iLightenConfigOutServiceLIZ.LJIIJ();
        } else {
            zLJIIJ = false;
        }
        return Boolean.valueOf(zLJIIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJZ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJZ = iLightenConfigOutServiceLIZ.LJJZ();
        } else {
            zLJJZ = false;
        }
        return Boolean.valueOf(zLJJZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJJJJI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJJJJI = iLightenConfigOutServiceLIZ.LJJJJI();
        } else {
            zLJJJJI = true;
        }
        return Boolean.valueOf(zLJJJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLightenConfigOutServiceLIZ.LJJIIZ();
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int iLJI;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            iLJI = iLightenConfigOutServiceLIZ.LJI();
        } else {
            iLJI = 0;
        }
        return Integer.valueOf(iLJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJIL;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJIL = iLightenConfigOutServiceLIZ.LJIL();
        } else {
            zLJIL = false;
        }
        return Boolean.valueOf(zLJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zLJIJJ;
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (iLightenConfigOutServiceLIZ != null) {
            zLJIJJ = iLightenConfigOutServiceLIZ.LJIJJ();
        } else {
            zLJIJJ = true;
        }
        return Boolean.valueOf(zLJIJJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILightenConfigOutService.class, false);
        if (serviceFromMap != null) {
            return (ILightenConfigOutService) serviceFromMap;
        }
        return LightenConfigService.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "life_mall_tempo2_engine_preload_view_disable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "life_mall_tempo2_engine_precreate_view_when_load_prototree", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = false;
        if (HostServiceUtilsKt.LJIJJ().LIZ("life_poi_fmp_windowcallback_opt", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        double ditoComponentStatsTeaRate = DitoCommonSettings.LIZ().getDitoComponentStatsTeaRate();
        if (ditoComponentStatsTeaRate > 0.0d && Math.random() <= ditoComponentStatsTeaRate) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return CollectionsKt__CollectionsKt.mutableListOf(com.bytedance.locallife.dito.provider.DitoSpiComponentManager.LJ.getValue().LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = TempoPreloadHelper.LIZ;
        return Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(TempoPreloadHelper.LJ, 1).getLong(TempoPreloadHelper.LJFF, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return HostServiceUtilsKt.LJJJJ().LIZIZ(LiveLifeSaaSUtil.LIZ(), PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN, PoiSkinMode.FORCE_WHITE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        final int iIntValue;
        C966890b9w c966890b9wLJJIJIIJIL;
        Integer numLIZIZ;
        C16PI c16pi = C16PK.LIZ;
        if (c16pi != null && (c966890b9wLJJIJIIJIL = c16pi.LJJIJIIJIL()) != null && (numLIZIZ = c966890b9wLJJIJIIJIL.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 1;
        }
        return new LruCache<String, Map<String, CubeConfig>>(iIntValue) { // from class: X.0puz
            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, Map<String, CubeConfig> map, Map<String, CubeConfig> map2) {
                Set<String> setKeySet;
                CubeConfig cubeConfig;
                final Map<String, CubeConfig> map3 = map;
                super.entryRemoved(z, str, map3, map2);
                if (map2 == null) {
                    if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        GoodsDetailOptManager.LIZJ.post(new Runnable() { // from class: X.0puy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Set<String> setKeySet2;
                                Map<String, CubeConfig> map4 = map3;
                                if (map4 != null && (setKeySet2 = map4.keySet()) != null) {
                                    Map<String, CubeConfig> map5 = map3;
                                    Iterator<T> it = setKeySet2.iterator();
                                    while (it.hasNext()) {
                                        CubeConfig cubeConfig2 = map5.get(it.next());
                                        if (cubeConfig2 != null) {
                                            C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                                            Cube.LJIIJ(cubeConfig2);
                                        }
                                    }
                                }
                            }
                        });
                        return;
                    }
                    if (map3 == null || (setKeySet = map3.keySet()) == null) {
                        return;
                    }
                    Iterator<T> it = setKeySet.iterator();
                    while (it.hasNext() && (cubeConfig = map3.get(it.next())) != null) {
                        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                        Cube.LJIIJ(cubeConfig);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (String) HostServiceUtilsKt.LJJJJLI().LIZ(String.class, "", "poi_goods_detail_fall_back_to_fe");
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (String) HostServiceUtilsKt.LJJJJLI().LIZ(String.class, "", "poi_goods_detail_payfooter_to_native");
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C1917940ztt c1917940ztt = (C1917940ztt) HostServiceUtilsKt.LJIJJ().LIZJ("poi_detail_chunk_rate_delay_strategy", C1917940ztt.class, null);
        if (c1917940ztt == null) {
            return PoiChunkDelayStrategyExperiment.LIZ;
        }
        return c1917940ztt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Lazy lazy = PoiTempo2JsonConfig.LIZIZ;
        if (lazy.getValue() == null) {
            return PoiTempo2JsonConfig.LIZ;
        }
        return (C1871140ygP) C02A8.LIZ((String) lazy.getValue(), C1871140ygP.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
        if (poiSettingLIZ != null && Intrinsics.areEqual(poiSettingLIZ.LIZJ(), Boolean.FALSE)) {
            return 1;
        }
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        C1869730ye8 c1869730ye8 = Tempo2ConfigAB.LIZ;
        C1869730ye8 c1869730ye82 = (C1869730ye8) aBManager.getValueSafely(true, "tempo2_config", 31744, C1869730ye8.class, c1869730ye8);
        if (c1869730ye82 != null) {
            return c1869730ye82;
        }
        return c1869730ye8;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        IDraweeConfigOutService iDraweeConfigOutServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDraweeConfigOutService.class, false);
        if (serviceFromMap != null) {
            iDraweeConfigOutServiceLIZIZ = (IDraweeConfigOutService) serviceFromMap;
        } else {
            iDraweeConfigOutServiceLIZIZ = DraweeConfigOutService.LIZIZ();
        }
        if (iDraweeConfigOutServiceLIZIZ != null) {
            return iDraweeConfigOutServiceLIZIZ.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Lazy lazy = FrescoInvalidateOptAB.LIZ;
        boolean z = true;
        if (((Number) FrescoInvalidateOptAB.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fresco_invalidate_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = ImageCacheActivityWhiteList.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "image_cache_activity_white_list", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = ImageCacheActivityWhiteList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "image_queue_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "image_queue_threshold", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "image_queue_watch_dog_gap", 31744, 300));
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if ((ImageThreadAB.LIZ() & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if ((ImageThreadAB.LIZ() & 4) == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if ((ImageThreadAB.LIZ() & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "image_thread_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "image_thread_priority", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if (((Number) AnimCallBackAB.LIZ.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (((Number) AnimCallBackAB.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if (((Number) AnimCallBackAB.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "image_anim_callback_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fresco_detach_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Lazy lazy = ProgressUpdateOptAB.LIZ;
        boolean z = true;
        if (((Number) ProgressUpdateOptAB.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "image_progress_update", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_creation_shield_aigc_template", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_multi_slots_template_filter_aigc", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_lora_shield_aigc_template", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1878670ysY c1878670ysY = AiTextStickerConfigureExperiment.LIZ;
        C1878670ysY c1878670ysY2 = (C1878670ysY) settingsManager.getValueSafely("ai_text_sticker_config_key", C1878670ysY.class, c1878670ysY);
        if (c1878670ysY2 != null) {
            return c1878670ysY2;
        }
        return c1878670ysY;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C568030M9m(get$arr$(422), new AlbumKitInitializer$initAlbumKit$1$2$2(AlbumKitInitializer.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "studio_tarot_v2_mock_fail", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (C1578430r4I) ABManager.getInstance().getValueSafely(true, "c2_bottom_tab_entrance_cache_config", 31744, C1578430r4I.class, C2BottomTabEntranceCacheExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_quick_gif_recommend_input_search", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_image_main_handler_opt_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_image_set_monitor_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_image_set_monitor_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getIStyleRecommendConfig();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_image_type_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_image_multi_request_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_image_priority_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_image_resize_options_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_dynamic_adjust_memory_threshold", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_import_video_disable_fake_frame", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_image_custom_switch", 31744, 0);
        Lazy lazy = SearchCustomImageCacheExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AndroidxEnforceMainThreadAB", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "effect_model_sensitive_mem_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_bottom_tab_icon_cache_size", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bottom_tab_icon_text_new_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        C1894210zHc c1894210zHc = IMDiskCacheOpt.LIZ;
        C1894210zHc c1894210zHc2 = (C1894210zHc) aBManager.getValueSafely(true, "im_disk_cache_opt", 31744, C1894210zHc.class, c1894210zHc);
        if (c1894210zHc2 != null) {
            return c1894210zHc2;
        }
        return c1894210zHc;
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_fresco_cache_with_md5", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_encrypt_fresco_cache_on_off", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("im_private_fresco_cache_on_off", 1);
        Lazy lazy = ImFrescoPrivateCacheSetting.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_fresco_high_frequency_disk", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "main_tetris_log_detail_enable", 31744, 0);
        Lazy lazy = TetrisLogEnable.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sync_smart_chapter_non_block_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "publish_ai_chapter_asyn_2", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "monitor_request_layout_thread", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        C1886740z5Z c1886740z5Z = CommoditySearchImageExperiments.LIZ;
        C1886740z5Z c1886740z5Z2 = (C1886740z5Z) aBManager.getValueSafely(true, "ecom_search_image_url_transform_enable", 31744, C1886740z5Z.class, c1886740z5Z);
        if (c1886740z5Z2 == null) {
            C1886740z5Z c1886740z5Z3 = CommoditySearchImageExperiments.LIZ;
            return c1886740z5Z;
        }
        return c1886740z5Z2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        if (C1901530zTQ.LIZJ == null) {
            C1901530zTQ.LIZJ = new C1901530zTQ();
        }
        C1901530zTQ c1901530zTQ = C1901530zTQ.LIZJ;
        Intrinsics.checkNotNull(c1901530zTQ);
        return c1901530zTQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if ((IMFormatFpsOptExp.LIZ() & 32) == 32) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if (IMFormatFpsOptExp.LIZJ() && (IMFormatFpsOptExp.LIZ() & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if ((IMFormatFpsOptExp.LIZ() & 4) == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        if ((IMFormatFpsOptExp.LIZ() & 16) == 16) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_format_fps_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_fresco_pre_load_on_off", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_unzip_security_bugfix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_image_preload_mem_key", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = StreakPetWidgetDowngradeDeviceSettings.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("im_streak_pet_widget_downgrade_device_config", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = StreakPetWidgetDowngradeDeviceSettings.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_streak_pet_widget_downgrade_size_config", 13));
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1893900zH7 c1893900zH7 = ABFrescoAnimOptConfig.LIZ;
        C1893900zH7 c1893900zH72 = (C1893900zH7) settingsManager.getValueSafely("fresco_anim_opt_config", C1893900zH7.class, c1893900zH7);
        if (c1893900zH72 == null) {
            C1893900zH7 c1893900zH73 = ABFrescoAnimOptConfig.LIZ;
            return c1893900zH7;
        }
        return c1893900zH72;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_animation_detach_clear_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_animation_reuse_bugfix_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_calculate_color_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_default_resize_option", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_disable_sharp_for_non_screen_request", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_disk_cache_query_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1891860zDp c1891860zDp = ABFrescoExceedTheLimitBitmapMonitorConfig.LIZ;
        C1891860zDp c1891860zDp2 = (C1891860zDp) settingsManager.getValueSafely("fresco_exceed_the_limit_bitmap_monitor_config", C1891860zDp.class, c1891860zDp);
        if (c1891860zDp2 == null) {
            C1891860zDp c1891860zDp3 = ABFrescoExceedTheLimitBitmapMonitorConfig.LIZ;
            return c1891860zDp;
        }
        return c1891860zDp2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_file_provider_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_fix_hardware_bitmap_copy_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_fix_heif_parse_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_fix_vvic_decode_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        C1887670z74 c1887670z74 = ABFrescoGlobalSharpConfigOpt.LIZ;
        C1887670z74 c1887670z742 = (C1887670z74) aBManager.getValueSafely(true, "fresco_global_sharp_config_opt", 31744, C1887670z74.class, c1887670z74);
        if (c1887670z742 == null) {
            C1887670z74 c1887670z743 = ABFrescoGlobalSharpConfigOpt.LIZ;
            return c1887670z74;
        }
        return c1887670z742;
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_gpu_cache_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_image_oom_opt_strategy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_lazy_init_big_image_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_lighten_config_proxy_init_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_mdl_cancel_add_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_mdl_cancel_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_monitor_report_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_network_producer_header_interceptor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_new_result_msg_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_pure_ttnet_dp_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_pure_ttnet_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_rgba_for_post_processor_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1892100zED c1892100zED = ABFrescoRequestAddHeaderOpt.LIZ;
        C1892100zED c1892100zED2 = (C1892100zED) settingsManager.getValueSafely("argus_img_csrf_header", C1892100zED.class, c1892100zED);
        if (c1892100zED2 == null) {
            C1892100zED c1892100zED3 = ABFrescoRequestAddHeaderOpt.LIZ;
            return c1892100zED;
        }
        return c1892100zED2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1892110zEE c1892110zEE = ABFrescoRequestAddSecHeaderOpt.LIZ;
        C1892110zEE c1892110zEE2 = (C1892110zEE) settingsManager.getValueSafely("img_disable_ttnet_cookie", C1892110zEE.class, c1892110zEE);
        if (c1892110zEE2 == null) {
            C1892110zEE c1892110zEE3 = ABFrescoRequestAddSecHeaderOpt.LIZ;
            return c1892110zEE;
        }
        return c1892110zEE2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_request_dedup_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        C1891560zDL c1891560zDL = ABFrescoRequestPriorityOpt.LIZ;
        C1891560zDL c1891560zDL2 = (C1891560zDL) aBManager.getValueSafely(true, "fresco_request_priority_opt_v2", 31744, C1891560zDL.class, c1891560zDL);
        if (c1891560zDL2 == null) {
            C1891560zDL c1891560zDL3 = ABFrescoRequestPriorityOpt.LIZ;
            return c1891560zDL;
        }
        return c1891560zDL2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_request_priority_by_scene", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fresco_request_priority_single_thread", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "fresco_request_url_sort_opt", 31744, 0);
        Lazy lazy = ABFrescoRequestUrlSortOpt.LIZ;
        if (intValue == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_reuse_memory_cache_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_enable_security_tag", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_sensible_monitor_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_simple_drawee_view_anr_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_url_expire_time_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_write_disk_callback_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        ABHangoutHistoryCustomCache.Config config = ABHangoutHistoryCustomCache.LIZ;
        ABHangoutHistoryCustomCache.Config config2 = (ABHangoutHistoryCustomCache.Config) aBManager.getValueSafely(true, "AWEHangoutHistoryImageCacheConfig", 31744, ABHangoutHistoryCustomCache.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "douyin_image_config_experiments_opt", 31744, 0);
        Lazy lazy = ABImageConfigExperimentsOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "douyin_image_config_experiments_opt", 31744, 0);
        Lazy lazy = ABImageConfigExperimentsOpt.LIZ;
        if (intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_live_photo_save_switch", 31744, 15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getQueryDataCallback();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        if (C1901530zTQ.LIZJ == null) {
            C1901530zTQ.LIZJ = new C1901530zTQ();
        }
        C1901530zTQ c1901530zTQ = C1901530zTQ.LIZJ;
        Intrinsics.checkNotNull(c1901530zTQ);
        return c1901530zTQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        if (C1901620zTZ.LIZJ == null) {
            synchronized (C1901620zTZ.class) {
                if (C1901620zTZ.LIZJ == null) {
                    C1901620zTZ.LIZJ = C1901620zTZ.LIZJ();
                }
            }
        }
        return C1901620zTZ.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        if (((C1893940zHB) ABMLVideoImageCustomCache.LIZIZ.getValue()).LIZIZ()) {
            return "ml_video_image_cache";
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        File fileLJI;
        if (FrescoInitOpt.LIZ()) {
            fileLJI = C2231721CGh.LJII();
        } else {
            fileLJI = C2231721CGh.LJI();
        }
        if (fileLJI == null) {
            return null;
        }
        return new File(fileLJI, "ml_first_feed_cache_for_bitmap");
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_tea_monitor_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("activity");
        if (systemService instanceof ActivityManager) {
            return (ActivityManager) systemService;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "goods_detail_image_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        C1903730zWy c1903730zWy = PoiAnchorPreloadAb.LIZ;
        C1903730zWy c1903730zWy2 = (C1903730zWy) aBManager.getValueSafely(true, "poi_anchor_preload_config", 31744, C1903730zWy.class, c1903730zWy);
        if (c1903730zWy2 == null) {
            C1903730zWy c1903730zWy3 = PoiAnchorPreloadAb.LIZ;
            return c1903730zWy;
        }
        return c1903730zWy2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dynamic_cover_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_album_auto_film_edit_panel_none", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "album_one_click_filming_reuse_tarot_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creative_creation_xbiz", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_basic_uei", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "slide_generic_template_reuse_tarot_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "template_enable_use_common_frame_extra_feature_force", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_creative_mob_monitor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_generic_template_custom_info", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "template_apply_enable_tts_preprocess", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_multi_photo_c300_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_multi_photo_clip128_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "preset_extract_use_clip_128_30m_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_slidebar_multi_clip128_feature_force", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_slidebar_single_pic_clip128_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_slidebar_single_pic_clip128_feature_force", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_slidebar_single_video_c300_feature_force", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_slidebar_single_video_clip128_feature_force", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "extract_close_frame_and_feature_opt_v2_use_in_edit_music", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "extract_frame_and_feature_opt_v2_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "extract_frame_and_feature_opt_v2_switch_in_edit_page", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "local_feature_analysis_ve", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mix_material_edit_one_click_reuse_tarot_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "multi_photo_one_click_filming_reuse_tarot_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "oneclick_film_speed_up_all", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "recommend_template_interface_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_livephoto_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "switch_template_no_refresh_panel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        C1294660jgb c1294660jgb = TarotExtractFrameNewRatioConfig.LIZ;
        C1294660jgb c1294660jgb2 = (C1294660jgb) aBManager.getValueSafely(true, "tarot_extract_frame_use_new_ratio", 31744, C1294660jgb.class, c1294660jgb);
        if (c1294660jgb2 != null) {
            return c1294660jgb2;
        }
        return c1294660jgb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tarot_feature_bean_cache_size", 31744, 15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int intValue;
        if (TemplateFollowSupportCropHighLightTime.LIZ()) {
            intValue = ABManager.getInstance().getIntValue(true, "template_follow_support_crop_wait_result", 31744, 2);
        } else {
            intValue = 0;
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_launcher_crash", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_fix_sc_save_instance_anr", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "tools_template_aigc_timeout_time", 31744, 60000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_loading_template_interval_common", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_loading_template_interval_koutou", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "tools_template_prepare_timeout_time", 31744, 60000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_template_prepare_koutu", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        WeakNetworkAlbumAutoFilmConfigModel weakNetworkAlbumAutoFilmConfigModel = WeakNetworkAlbumAutoFilmConfig.LIZ;
        WeakNetworkAlbumAutoFilmConfigModel weakNetworkAlbumAutoFilmConfigModel2 = (WeakNetworkAlbumAutoFilmConfigModel) aBManager.getValueSafely(true, "weak_network_album_auto_film_config", 31744, WeakNetworkAlbumAutoFilmConfigModel.class, weakNetworkAlbumAutoFilmConfigModel);
        if (weakNetworkAlbumAutoFilmConfigModel2 == null) {
            WeakNetworkAlbumAutoFilmConfigModel weakNetworkAlbumAutoFilmConfigModel3 = WeakNetworkAlbumAutoFilmConfig.LIZ;
            return weakNetworkAlbumAutoFilmConfigModel;
        }
        return weakNetworkAlbumAutoFilmConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_slides_recommend_decode_frame", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "mixed_materials_edit_page_pre_publish_delay_experiments", 31744, 800L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_publish_exp_opt_edit_page_pre_publish_dont_copy_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "infini_single_video_edit_page_pre_publish_restart_delay_experiments", 31744, 400L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "infini_single_video_edit_page_pre_publish_start_delay_experiments", 31744, 800L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "slides_edit_page_pre_publish_delay_experiments", 31744, 800L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ScanJsbRefactorSettings.LIZ;
        return (C1868110ybW) settingsManager.getValueSafely("scan_jsb_refactor_settings", C1868110ybW.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new TransmitThreadPoolExecutor(1, 20, 3L, TimeUnit.SECONDS, new SynchronousQueue(), new RejectedExecutionHandler() { // from class: X.0zLq
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                KProperty[] kPropertyArr = SlcGeckoTemplateMgr.LIZ;
                SlcGeckoTemplateMgr.LIZJ.execute(runnable);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "shoot_scan_other_entrance", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = ShootScanOtherEntranceBlockList.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("shoot_scan_other_entrance_block_list", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = ShootScanOtherEntranceBlockList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Lazy lazy = ToolEditAlbumAutoFilmBackResumeOptimize.LIZ;
        return Boolean.valueOf(((Boolean) ToolEditAlbumAutoFilmBackResumeOptimize.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("camera_position_config_max_frame_size_setting", CameraPositionConfigMaxFrameSize.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("camera_position_search_page_size_setting", 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("camera_position_search_wait_time_setting", CameraPositionSearchWaitTime.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (StoryRingGradientConfig) SettingsManager.getInstance().getValueSafely("skylight_story_ring_gradient_config", StoryRingGradientConfig.class, StoryRingGradientSettings.DEFAULT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_preset_prepare_max_wait_time", 31744, 10000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "publish_ai_chapter_asyn_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "publish_smart_chapter_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
        if (iAVInitialIzerConfigProviderService != null) {
            return iAVInitialIzerConfigProviderService.getICreativeMonitorInterceptor();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
        if (iAVInitialIzerConfigProviderService != null) {
            return iAVInitialIzerConfigProviderService.getICreativeNetworkService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
        if (iAVInitialIzerConfigProviderService != null) {
            return iAVInitialIzerConfigProviderService.getICreativeStyleProgressService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creative_creation_xbiz_new_event", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_preprocess_template_material_proceed_edit", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_recover_for_sdk_config", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "editkit_fix_resource_path_is_null_check", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "edit_page_support_one_click_fimling_list_count", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_mix_material_edit_one_click_film_auto_apply", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_mix_material_edit_one_click_film_c300_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_mix_material_edit_one_click_film_c300_feature_force", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_mix_material_edit_one_click_film_clip128_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_mix_material_edit_one_click_film_clip128_feature_force", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_mix_material_edit_one_click_film_data_count", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        String stringValue = ABManager.getInstance().getStringValue(true, "tools_mix_material_edit_one_click_film_panel_name", 31744, "multi_with_video_filming");
        if (stringValue == null) {
            Lazy lazy = MixMaterialEditOneClickFilmPanelName.LIZ;
            return "multi_with_video_filming";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_mix_material_edit_one_click_film_ve_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_mix_material_edit_one_click_film_ve_frame_count", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        C787050UnM c787050UnM = MixMaterialEditOneClickFilmVeFrameRatio.LIZ;
        C787050UnM c787050UnM2 = (C787050UnM) aBManager.getValueSafely(true, "tools_mix_material_edit_one_click_film_ve_frame_ratio", 31744, C787050UnM.class, c787050UnM);
        if (c787050UnM2 == null) {
            C787050UnM c787050UnM3 = MixMaterialEditOneClickFilmVeFrameRatio.LIZ;
            return c787050UnM;
        }
        return c787050UnM2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_edit_album_auto_film_back_resume_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ImageExperiments.LIZ.getClass();
        return new LruCache(((Number) ImageExperiments.LJI.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_edit_album_auto_film_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(Math.max(((Number) MixMaterialEditOneClickFilmDataCount.LIZ.getValue()).intValue(), EditPageGenericTemplatePanelRecommendCount.LIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "debug_simulate_first_frame_observe_fail", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "infini_publish_time_opt_edit_page_first_frame", 31744, -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "acc_camera_ai_clip_image_duration_cancel_limit", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "acc_camera_ai_clip_video_max_duration", 31744, 60));
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "acc_camera_ai_clip_video_max_duration_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "acc_edit_ai_clip_loading_cancel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "acc_camera_ai_clip_track_duration", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_edit_play_control_new_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Float.valueOf(UtilityKotlinExtentionsKt.LIZIZ((int) (11 * 1.15f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean zIsNeedToSwitchToHttps = true;
        try {
            IMusicHttpsSwitch iMusicHttpsSwitchCreateIMusicHttpsSwitchbyMonsterPlugin = MusicHttpsSwitch.createIMusicHttpsSwitchbyMonsterPlugin(false);
            if (iMusicHttpsSwitchCreateIMusicHttpsSwitchbyMonsterPlugin != null) {
                zIsNeedToSwitchToHttps = iMusicHttpsSwitchCreateIMusicHttpsSwitchbyMonsterPlugin.isNeedToSwitchToHttps();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.MusicExternalServiceImpl$settingConfig$2$9", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Boolean.valueOf(zIsNeedToSwitchToHttps);
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ABManager aBManager = ABManager.getInstance();
        GDImagePreloadOptions gDImagePreloadOptions = GoodsDetailImagePreloadToMemAB.LIZIZ;
        GDImagePreloadOptions gDImagePreloadOptions2 = (GDImagePreloadOptions) aBManager.getValueSafely(true, "life_goods_detail_image_prefetch_to_mem", 31744, GDImagePreloadOptions.class, gDImagePreloadOptions);
        if (gDImagePreloadOptions2 == null) {
            GoodsDetailImagePreloadToMemAB.LIZ.getClass();
            return gDImagePreloadOptions;
        }
        return gDImagePreloadOptions2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getIMetaInfoConfig();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getFileMetaInfoQueryCallback();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getIVESDKVideoMetaQueryService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "publish_video_cache_delete_record_count_switch", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_video_cache_delete_record_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "thumb_change_fresco_load_v2", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "thumb_change_fresco_load_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_image_mix_template_request", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "edit_page_generic_effect_right_recommend_fetch_count", 31744, 120));
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_report_template_size", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_album_auto_film_c300_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_album_auto_film_c300_feature_force", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_album_auto_film_clip128_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_album_auto_film_clip128_feature_force", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_album_auto_film_ve_c3_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_album_auto_film_ve_feature", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_generic_template_ve_async_extract_feature", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Float.valueOf(UtilityKotlinExtentionsKt.LIZIZ((int) (12 * 1.15f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_generic_template_extract_frame_count", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_generic_template_extract_frame_count_for_multi_materials", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_generic_template_extract_frame_count_for_single_image", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_generic_template_extract_frame_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_generic_template_extract_frame_strategy_for_multi_materials", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_generic_template_extract_frame_strategy_for_single_image", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        String stringValue = ABManager.getInstance().getStringValue(true, "tools_preset_apply_template_align_mode", 31744, "align_video");
        if (stringValue == null) {
            return "align_video";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_preset_apply_template_nle_track_opti", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C084N c084n = ToolsSmartAlbumVEExtractorRatio.LIZ;
        C084N c084n2 = (C084N) settingsManager.getValueSafely("tools_album_auto_film_ve_frame_extractor_ratio_android", C084N.class, c084n);
        if (c084n2 == null) {
            C084N c084n3 = ToolsSmartAlbumVEExtractorRatio.LIZ;
            return c084n;
        }
        return c084n2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_album_auto_film_ve_frame_count", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        NPRecommendScene nPRecommendScene = NPRecommendScene.MIX;
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new C1876070yoM(nPRecommendScene, applicationContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        AppGenericTemplateService.LIZ.LJJIJL();
        NPRecommendScene nPRecommendScene = NPRecommendScene.MIX;
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new C1876070yoM(nPRecommendScene, applicationContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "als_first_frame_monitor_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        FileAdapterUtils fileAdapterUtils = FileAdapterUtils.LIZ;
        fileAdapterUtils.getClass();
        InterfaceC1880970ywG interfaceC1880970ywG = (InterfaceC1880970ywG) FileAdapterUtils.LJII.getValue(fileAdapterUtils, FileAdapterUtils.LIZIZ[3]);
        if (interfaceC1880970ywG != null) {
            return interfaceC1880970ywG.getApplication();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getFileAdapterApplicationProvider();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getIExtraImageMimeTypeProvider();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getIFileAdapterConfig();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getIMediaMimeTypeParser();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibApiInitConfigProviderService iCreativexLibApiInitConfigProviderService = (ICreativexLibApiInitConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibApiInitConfigProviderService.class));
        if (iCreativexLibApiInitConfigProviderService != null) {
            return iCreativexLibApiInitConfigProviderService.getFileAdapterAndroidRErrorInfoReportCallback();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return Boolean.valueOf(((Boolean) C1646450sq0.LJJLIIIJJIZ.getValue(null, C1646450sq0.LIZ[62])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1901360zT9(LynxBaseUI.class).LIZ("getOriginLeft", new Class[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1901360zT9(LynxPerfMetric.class).LIZ("isHasActualFMP", new Class[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1901360zT9(LynxViewClient.class).LIZ("onTimingSetup", new Class[]{Map.class});
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new C1901360zT9(LynxView.class).LIZ("setExtraTiming", new Class[]{Map.class});
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        VEMomentsAlgorithm vEMomentsAlgorithm = new VEMomentsAlgorithm();
        VEAlgorithmInitParams vEAlgorithmInitParams = new VEAlgorithmInitParams();
        vEAlgorithmInitParams.initType = VEAlgorithmInitParams.VE_ALGORITHM_INIT_TYPE.TYPE_AI_TEMPLATE;
        vEAlgorithmInitParams.serviceCount = 1;
        VEAlgorithmSuperParams vEAlgorithmSuperParams = new VEAlgorithmSuperParams();
        vEAlgorithmSuperParams.initModelConfig = 2349L;
        vEMomentsAlgorithm.initAlgorithm(vEAlgorithmInitParams, vEAlgorithmSuperParams);
        return vEMomentsAlgorithm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        VEMomentsAlgorithm vEMomentsAlgorithm = new VEMomentsAlgorithm();
        VEAlgorithmInitParams vEAlgorithmInitParams = new VEAlgorithmInitParams();
        vEAlgorithmInitParams.initType = VEAlgorithmInitParams.VE_ALGORITHM_INIT_TYPE.TYPE_AI_TEMPLATE;
        vEAlgorithmInitParams.serviceCount = 1;
        VEAlgorithmSuperParams vEAlgorithmSuperParams = new VEAlgorithmSuperParams();
        vEAlgorithmSuperParams.initModelConfig = 2349L;
        vEMomentsAlgorithm.initAlgorithm(vEAlgorithmInitParams, vEAlgorithmSuperParams);
        return vEMomentsAlgorithm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        double ditoReportEventToTeaRate = AwemeDitoSettings.LIZ().getDitoReportEventToTeaRate();
        if (ditoReportEventToTeaRate >= 1.0d) {
            return Boolean.TRUE;
        }
        if (ditoReportEventToTeaRate > 0.0d && new SecureRandom().nextDouble() <= ditoReportEventToTeaRate) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        double ditoComponentStatsTeaRate = AwemeDitoSettings.LIZ().getDitoComponentStatsTeaRate();
        if (ditoComponentStatsTeaRate > 0.0d && new SecureRandom().nextDouble() <= ditoComponentStatsTeaRate) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        double ditoLynxDecodeStateTeaRate = AwemeDitoSettings.LIZ().getDitoLynxDecodeStateTeaRate();
        if (ditoLynxDecodeStateTeaRate > 0.0d && new SecureRandom().nextDouble() <= ditoLynxDecodeStateTeaRate) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        double ditoParseStatsTeaRate = AwemeDitoSettings.LIZ().getDitoParseStatsTeaRate();
        if (ditoParseStatsTeaRate > 0.0d && new SecureRandom().nextDouble() <= ditoParseStatsTeaRate) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        String ectagTemplateUrl;
        boolean z;
        SlcEnvInfo envInfo;
        Lazy<SlcTemplatePreloadInfo> lazy = ECTagViewWrapper.d;
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null && (envInfo = config.getEnvInfo()) != null) {
            ectagTemplateUrl = envInfo.getEctagTemplateUrl();
        } else {
            ectagTemplateUrl = null;
        }
        String strLJIILL = C0DZ4.LJIILL(ectagTemplateUrl);
        if (strLJIILL != null && !StringsKt__StringsKt.isBlank(strLJIILL)) {
            z = false;
        } else {
            z = true;
        }
        SlcDebug.LIZ(true ^ z, null, get$arr$(18));
        if (strLJIILL == null) {
            strLJIILL = "";
        }
        return new SlcTemplatePreloadInfo("ectag", strLJIILL, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
        InterfaceC1007190cCw interfaceC1007190cCwLIZ = C1912680zlP.LIZ();
        boolean z = false;
        if (interfaceC1007190cCwLIZ != null) {
            Integer num = (Integer) ((C1905200zZL) interfaceC1007190cCwLIZ).LIZ(Integer.TYPE, 0, "dito_performance_chain_enable");
            if (num != null && num.intValue() == 1) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        if (DitoCommonSettings.LIZ().getDitoReportEventToTeaRate() >= 1) {
            return Boolean.TRUE;
        }
        com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
        InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
        if (interfaceC1906730zboLJFF != null) {
            ((C1913300zmP) interfaceC1906730zboLJFF).LIZIZ();
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        double ditoLynxDecodeStateTeaRate = DitoCommonSettings.LIZ().getDitoLynxDecodeStateTeaRate();
        if (ditoLynxDecodeStateTeaRate > 0.0d && new SecureRandom().nextDouble() <= ditoLynxDecodeStateTeaRate) {
            z = true;
        } else {
            com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
            InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
            if (interfaceC1906730zboLJFF != null) {
                ((C1913300zmP) interfaceC1906730zboLJFF).LIZIZ();
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        double ditoParseStatsTeaRate = DitoCommonSettings.LIZ().getDitoParseStatsTeaRate();
        if (ditoParseStatsTeaRate > 0.0d && new SecureRandom().nextDouble() <= ditoParseStatsTeaRate) {
            z = true;
        } else {
            com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
            InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
            if (interfaceC1906730zboLJFF != null) {
                ((C1913300zmP) interfaceC1906730zboLJFF).LIZIZ();
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C1869740ye9 c1869740ye9 = new C1869740ye9();
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "tempo2_less_jni_opt", 31744, 0) != 1) {
            z = false;
        }
        c1869740ye9.LIZ = z;
        C1869730ye8 c1869730ye8 = Tempo2ConfigAB.LIZ;
        C1869730ye8 c1869730ye82 = (C1869730ye8) Tempo2ConfigAB.LIZIZ.getValue();
        Intrinsics.checkNotNullParameter(c1869730ye82, "<set-?>");
        c1869740ye9.LIZIZ = c1869730ye82;
        return c1869740ye9;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.nThread(2);
        builderNewBuilder.LIZIZ = "av-livephoto";
        builderNewBuilder.LIZLLL = new LinkedBlockingQueue(5);
        builderNewBuilder.LJ = new ThreadPoolExecutor.DiscardOldestPolicy();
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1893910zH8 c1893910zH8 = ABLiveGiftCustomCacheExperiment.LIZ;
            C1893910zH8 c1893910zH82 = (C1893910zH8) aBManager.getValueSafely(true, "live_gift_panel_custom_disk", 31744, C1893910zH8.class, c1893910zH8);
            if (c1893910zH82 == null) {
                C1893910zH8 c1893910zH83 = ABLiveGiftCustomCacheExperiment.LIZ;
                return c1893910zH8;
            }
            return c1893910zH82;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ABLiveGiftCustomCacheExperiment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1893910zH8 c1893910zH84 = ABLiveGiftCustomCacheExperiment.LIZ;
            return ABLiveGiftCustomCacheExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1893920zH9 c1893920zH9 = ABLiveInteractCustomCacheExperiment.LIZ;
            C1893920zH9 c1893920zH92 = (C1893920zH9) aBManager.getValueSafely(true, "live_interact_custom_disk", 31744, C1893920zH9.class, c1893920zH9);
            if (c1893920zH92 == null) {
                C1893920zH9 c1893920zH93 = ABLiveInteractCustomCacheExperiment.LIZ;
                return c1893920zH9;
            }
            return c1893920zH92;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ABLiveInteractCustomCacheExperiment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1893920zH9 c1893920zH94 = ABLiveInteractCustomCacheExperiment.LIZ;
            return ABLiveInteractCustomCacheExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1893930zHA c1893930zHA = ABUserProfileCustomDisk.LIZ;
            C1893930zHA c1893930zHA2 = (C1893930zHA) aBManager.getValueSafely(true, "user_profile_custom_disk", 31744, C1893930zHA.class, c1893930zHA);
            if (c1893930zHA2 == null) {
                C1893930zHA c1893930zHA3 = ABUserProfileCustomDisk.LIZ;
                return c1893930zHA;
            }
            return c1893930zHA2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ABUserProfileCustomDisk$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1893930zHA c1893930zHA4 = ABUserProfileCustomDisk.LIZ;
            return ABUserProfileCustomDisk.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C1893980zHF c1893980zHF;
        try {
            Object value = ABManager.getInstance().getValue(true, "im_fresco_disk_cache_optimize", 31744, C1893980zHF.class);
            Intrinsics.checkNotNull(value);
            c1893980zHF = (C1893980zHF) value;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ImFrescoDiskCacheOptimizeExp$expValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1893980zHF c1893980zHF2 = ImFrescoDiskCacheOptimizeExp.LIZ;
            c1893980zHF = ImFrescoDiskCacheOptimizeExp.LIZ;
        }
        if (c1893980zHF == null) {
            C1893980zHF c1893980zHF3 = ImFrescoDiskCacheOptimizeExp.LIZ;
            return ImFrescoDiskCacheOptimizeExp.LIZ;
        }
        return c1893980zHF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        int i = 0;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1877520yqh[]{new AbstractC1877520yqh() { // from class: X.0yw3
            /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC1877530yqi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZIZ() {
                /*
                    r10 = this;
                    r6 = 0
                    r3 = 1
                    boolean r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.isHarmony()     // Catch: java.lang.Throwable -> L36
                    if (r0 == 0) goto L30
                    java.lang.String r4 = com.ss.android.socialbase.appdownloader.util.HarmonyUtils.getHarmonyVersion()     // Catch: java.lang.Throwable -> L36
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Throwable -> L36
                    java.lang.String r0 = "."
                    java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L36
                    r8 = 6
                    r9 = 0
                    r7 = r6
                    java.util.List r1 = kotlin.text.StringsKt.split$default(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L36
                    boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L36
                    if (r0 != 0) goto L49
                    java.lang.Object r0 = r1.get(r6)     // Catch: java.lang.Throwable -> L36
                    java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L36
                    int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L36
                    r0 = 3
                    if (r1 < r0) goto L30
                    goto L6b
                L30:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L36
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L36
                    goto L49
                L36:
                    r5 = move-exception
                    java.lang.String r4 = "c.s.a.u.aw.i.str4.w.BitmapSizeDowngradeStrategy"
                    java.lang.String r2 = "isHarmony3x"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r5)
                    kotlin.Result.m1866constructorimpl(r0)
                L49:
                    java.lang.String[] r0 = com.ss.android.ugc.aweme.im.streak.settings.StreakPetWidgetDowngradeDeviceSettings.LIZ
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.streak.settings.StreakPetWidgetDowngradeDeviceSettings.LIZIZ
                    java.lang.Object r2 = r0.getValue()
                    java.lang.Object[] r2 = (java.lang.Object[]) r2
                    java.lang.String r1 = android.os.Build.MODEL
                    java.lang.String r0 = "MODEL"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    java.util.Locale r0 = java.util.Locale.ROOT
                    java.lang.String r1 = r1.toLowerCase(r0)
                    java.lang.String r0 = "toLowerCase(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    boolean r0 = kotlin.collections.ArraysKt.contains(r2, r1)
                    if (r0 != r3) goto L6c
                L6b:
                    r6 = 1
                L6c:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1880840yw3.LIZIZ():boolean");
            }

            @Override // X.InterfaceC1877530yqi
            public final List<Bitmap> LIZJ(CloseableAnimatedImage image, List<Bitmap> input) {
                int frameCount;
                int iCeil;
                Intrinsics.checkNotNullParameter(image, "image");
                Intrinsics.checkNotNullParameter(input, "input");
                int iIntValue = ((Number) StreakPetWidgetDowngradeSizeSettings.LIZ.getValue()).intValue();
                AnimatedImage image2 = image.getImage();
                if (image2 != null) {
                    frameCount = image2.getFrameCount();
                } else {
                    frameCount = 0;
                }
                if (frameCount > iIntValue) {
                    iCeil = (int) Math.ceil(frameCount / iIntValue);
                } else {
                    iCeil = 1;
                }
                IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, frameCount), iCeil);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                    while (true) {
                        ArrayList arrayList = (ArrayList) input;
                        if (arrayList.size() < iIntValue) {
                            Bitmap bitmapLIZ = ImStreakPetWebpDowngradeStrategy.LIZ(image, first);
                            if (bitmapLIZ != null) {
                                arrayList.add(bitmapLIZ);
                            }
                            if (first == last) {
                                break;
                            }
                            first += step;
                        } else {
                            break;
                        }
                    }
                }
                return input;
            }
        }, new AbstractC1877520yqh() { // from class: X.0yqg
            @Override // X.InterfaceC1877530yqi
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.InterfaceC1877530yqi
            public final List<Bitmap> LIZJ(CloseableAnimatedImage image, List<Bitmap> input) {
                Intrinsics.checkNotNullParameter(image, "image");
                Intrinsics.checkNotNullParameter(input, "input");
                ArrayList arrayList = new ArrayList();
                int byteCount = 0;
                if (((ArrayList) input).isEmpty()) {
                    AnimatedImage image2 = image.getImage();
                    if (image2 != null) {
                        int frameCount = image2.getFrameCount();
                        for (int i2 = 0; i2 < frameCount; i2++) {
                            Bitmap bitmapLIZ = ImStreakPetWebpDowngradeStrategy.LIZ(image, i2);
                            if (bitmapLIZ != null) {
                                arrayList.add(bitmapLIZ);
                            }
                        }
                    }
                } else {
                    arrayList.addAll(input);
                }
                DisplayMetrics displayMetrics = C1740710vI2.LIZJ().getResources().getDisplayMetrics();
                int i3 = displayMetrics.widthPixels * 6 * displayMetrics.heightPixels;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    byteCount += ((Bitmap) it.next()).getByteCount();
                }
                if (byteCount <= i3) {
                    return arrayList;
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Bitmap bitmap = (Bitmap) it2.next();
                    float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost((i3 / arrayList.size()) / bitmap.getByteCount(), 1.0f);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) (bitmap.getWidth() * fCoerceAtMost), (int) (bitmap.getHeight() * fCoerceAtMost), true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                    arrayList2.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                }
                return arrayList2;
            }
        }});
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(listListOf);
        while (i < lastIndex) {
            AbstractC1877520yqh abstractC1877520yqh = (AbstractC1877520yqh) listListOf.get(i);
            i++;
            InterfaceC1877530yqi handler = (InterfaceC1877530yqi) listListOf.get(i);
            abstractC1877520yqh.getClass();
            Intrinsics.checkNotNullParameter(handler, "handler");
            abstractC1877520yqh.LIZ = handler;
        }
        return (AbstractC1877520yqh) CollectionsKt___CollectionsKt.first(listListOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1891810zDk c1891810zDk = ABDiskCacheEvictRatio.LIZ;
            C1891810zDk c1891810zDk2 = (C1891810zDk) aBManager.getValueSafely(true, "fresco_disk_evict_ratio", 31744, C1891810zDk.class, c1891810zDk);
            if (c1891810zDk2 == null) {
                C1891810zDk c1891810zDk3 = ABDiskCacheEvictRatio.LIZ;
                return c1891810zDk;
            }
            return c1891810zDk2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ABDiskCacheEvictRatio$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1891810zDk c1891810zDk4 = ABDiskCacheEvictRatio.LIZ;
            return ABDiskCacheEvictRatio.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            LightenInitConfig lightenInitConfig = LightenConfigSetting.LIZ;
            LightenInitConfig lightenInitConfig2 = (LightenInitConfig) settingsManager.getValueSafely("lighten_config", LightenInitConfig.class, lightenInitConfig);
            if (lightenInitConfig2 != null) {
                return lightenInitConfig2;
            }
            return lightenInitConfig;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.LightenConfigSetting$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return LightenConfigSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1891790zDi c1891790zDi = ABBigImgMemoryCache.LIZ;
            C1891790zDi c1891790zDi2 = (C1891790zDi) aBManager.getValueSafely(true, "big_image_memory_cache", 31744, C1891790zDi.class, c1891790zDi);
            if (c1891790zDi2 == null) {
                C1891790zDi c1891790zDi3 = ABBigImgMemoryCache.LIZ;
                return c1891790zDi;
            }
            return c1891790zDi2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABBigImgMemoryCache$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1891790zDi c1891790zDi4 = ABBigImgMemoryCache.LIZ;
            return ABBigImgMemoryCache.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            FrescoAutoSrConfig frescoAutoSrConfig = ABFrescoAutoSr.LIZ;
            FrescoAutoSrConfig frescoAutoSrConfig2 = (FrescoAutoSrConfig) aBManager.getValueSafely(true, "fresco_auto_sr", 31744, FrescoAutoSrConfig.class, frescoAutoSrConfig);
            if (frescoAutoSrConfig2 == null) {
                FrescoAutoSrConfig frescoAutoSrConfig3 = ABFrescoAutoSr.LIZ;
                return frescoAutoSrConfig;
            }
            return frescoAutoSrConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABFrescoAutoSr$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            FrescoAutoSrConfig frescoAutoSrConfig4 = ABFrescoAutoSr.LIZ;
            return ABFrescoAutoSr.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            FrescoCacheKeyHostOpt frescoCacheKeyHostOpt = ABFrescoCacheKeyHostOpt.LIZ;
            FrescoCacheKeyHostOpt frescoCacheKeyHostOpt2 = (FrescoCacheKeyHostOpt) aBManager.getValueSafely(true, "fresco_cache_key_host_opt", 31744, FrescoCacheKeyHostOpt.class, frescoCacheKeyHostOpt);
            if (frescoCacheKeyHostOpt2 == null) {
                FrescoCacheKeyHostOpt frescoCacheKeyHostOpt3 = ABFrescoCacheKeyHostOpt.LIZ;
                return frescoCacheKeyHostOpt;
            }
            return frescoCacheKeyHostOpt2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABFrescoCacheKeyHostOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            FrescoCacheKeyHostOpt frescoCacheKeyHostOpt4 = ABFrescoCacheKeyHostOpt.LIZ;
            return ABFrescoCacheKeyHostOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            FrescoCacheKeyOptConfig frescoCacheKeyOptConfig = ABFrescoCacheKeyOptConfig.LIZ;
            FrescoCacheKeyOptConfig frescoCacheKeyOptConfig2 = (FrescoCacheKeyOptConfig) aBManager.getValueSafely(true, "fresco_cache_key_opt_config", 31744, FrescoCacheKeyOptConfig.class, frescoCacheKeyOptConfig);
            if (frescoCacheKeyOptConfig2 == null) {
                FrescoCacheKeyOptConfig frescoCacheKeyOptConfig3 = ABFrescoCacheKeyOptConfig.LIZ;
                return frescoCacheKeyOptConfig;
            }
            return frescoCacheKeyOptConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABFrescoCacheKeyOptConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            FrescoCacheKeyOptConfig frescoCacheKeyOptConfig4 = ABFrescoCacheKeyOptConfig.LIZ;
            return ABFrescoCacheKeyOptConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            ControllerListenerConfig controllerListenerConfig = ABFrescoControllerListener.LIZ;
            ControllerListenerConfig controllerListenerConfig2 = (ControllerListenerConfig) aBManager.getValueSafely(true, "fresco_controller_listener_config", 31744, ControllerListenerConfig.class, controllerListenerConfig);
            if (controllerListenerConfig2 == null) {
                ControllerListenerConfig controllerListenerConfig3 = ABFrescoControllerListener.LIZ;
                return controllerListenerConfig;
            }
            return controllerListenerConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABFrescoControllerListener$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ControllerListenerConfig controllerListenerConfig4 = ABFrescoControllerListener.LIZ;
            return ABFrescoControllerListener.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            FrescoDiskCacheConfig frescoDiskCacheConfig = ABFrescoDiskCacheConfig.LIZ;
            FrescoDiskCacheConfig frescoDiskCacheConfig2 = (FrescoDiskCacheConfig) aBManager.getValueSafely(true, "fresco_disk_cache_config", 31744, FrescoDiskCacheConfig.class, frescoDiskCacheConfig);
            if (frescoDiskCacheConfig2 == null) {
                FrescoDiskCacheConfig frescoDiskCacheConfig3 = ABFrescoDiskCacheConfig.LIZ;
                return frescoDiskCacheConfig;
            }
            return frescoDiskCacheConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABFrescoDiskCacheConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            FrescoDiskCacheConfig frescoDiskCacheConfig4 = ABFrescoDiskCacheConfig.LIZ;
            return ABFrescoDiskCacheConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            FrescoDiskCacheCountOptConfig frescoDiskCacheCountOptConfig = ABFrescoDiskCacheCountOptConfig.LIZ;
            FrescoDiskCacheCountOptConfig frescoDiskCacheCountOptConfig2 = (FrescoDiskCacheCountOptConfig) aBManager.getValueSafely(true, "fresco_disk_cache_count_opt_config", 31744, FrescoDiskCacheCountOptConfig.class, frescoDiskCacheCountOptConfig);
            if (frescoDiskCacheCountOptConfig2 == null) {
                FrescoDiskCacheCountOptConfig frescoDiskCacheCountOptConfig3 = ABFrescoDiskCacheCountOptConfig.LIZ;
                return frescoDiskCacheCountOptConfig;
            }
            return frescoDiskCacheCountOptConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABFrescoDiskCacheCountOptConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            FrescoDiskCacheCountOptConfig frescoDiskCacheCountOptConfig4 = ABFrescoDiskCacheCountOptConfig.LIZ;
            return ABFrescoDiskCacheCountOptConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            FrescoFadeDurationConfig frescoFadeDurationConfig = ABFrescoFadeDurationConfig.LIZ;
            FrescoFadeDurationConfig frescoFadeDurationConfig2 = (FrescoFadeDurationConfig) aBManager.getValueSafely(true, "fresco_fade_duration_config", 31744, FrescoFadeDurationConfig.class, frescoFadeDurationConfig);
            if (frescoFadeDurationConfig2 == null) {
                FrescoFadeDurationConfig frescoFadeDurationConfig3 = ABFrescoFadeDurationConfig.LIZ;
                return frescoFadeDurationConfig;
            }
            return frescoFadeDurationConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABFrescoFadeDurationConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            FrescoFadeDurationConfig frescoFadeDurationConfig4 = ABFrescoFadeDurationConfig.LIZ;
            return ABFrescoFadeDurationConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1891840zDn c1891840zDn = ABFrescoImageRequestOpt.LIZ;
            C1891840zDn c1891840zDn2 = (C1891840zDn) aBManager.getValueSafely(true, "fresco_image_request_opt", 31744, C1891840zDn.class, c1891840zDn);
            if (c1891840zDn2 == null) {
                C1891840zDn c1891840zDn3 = ABFrescoImageRequestOpt.LIZ;
                return c1891840zDn;
            }
            return c1891840zDn2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABFrescoImageRequestOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1891840zDn c1891840zDn4 = ABFrescoImageRequestOpt.LIZ;
            return ABFrescoImageRequestOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "fresco_request_url_sort_opt", 31744, 0);
        Lazy lazy = ABFrescoRequestUrlSortOpt.LIZ;
        if (intValue != 2 && ABManager.getInstance().getIntValue(true, "fresco_request_url_sort_opt", 31744, 0) != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "fresco_request_url_sort_opt", 31744, 0);
        Lazy lazy = ABFrescoRequestUrlSortOpt.LIZ;
        if (intValue != 1 && ABManager.getInstance().getIntValue(true, "fresco_request_url_sort_opt", 31744, 0) != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1892030zE6 c1892030zE6 = ABFrescoSROptV2.LIZ;
            C1892030zE6 c1892030zE62 = (C1892030zE6) aBManager.getValueSafely(true, "fresco_sr_opt_v2", 31744, C1892030zE6.class, c1892030zE6);
            if (c1892030zE62 == null) {
                C1892030zE6 c1892030zE63 = ABFrescoSROptV2.LIZ;
                return c1892030zE6;
            }
            return c1892030zE62;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABFrescoSROptV2$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1892030zE6 c1892030zE64 = ABFrescoSROptV2.LIZ;
            return ABFrescoSROptV2.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            HeifUrlReplaceConfig heifUrlReplaceConfig = ABHeifUrlReplace.LIZ;
            HeifUrlReplaceConfig heifUrlReplaceConfig2 = (HeifUrlReplaceConfig) aBManager.getValueSafely(true, "fresco_heif_url_replace", 31744, HeifUrlReplaceConfig.class, heifUrlReplaceConfig);
            if (heifUrlReplaceConfig2 == null) {
                HeifUrlReplaceConfig heifUrlReplaceConfig3 = ABHeifUrlReplace.LIZ;
                return heifUrlReplaceConfig;
            }
            return heifUrlReplaceConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABHeifUrlReplace$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            HeifUrlReplaceConfig heifUrlReplaceConfig4 = ABHeifUrlReplace.LIZ;
            return ABHeifUrlReplace.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1885100z2v c1885100z2v = ABIgnoreCacheOnlyFirst.LIZ;
            C1885100z2v c1885100z2v2 = (C1885100z2v) aBManager.getValueSafely(true, "ignore_cache_only_first", 31744, C1885100z2v.class, c1885100z2v);
            if (c1885100z2v2 == null) {
                C1885100z2v c1885100z2v3 = ABIgnoreCacheOnlyFirst.LIZ;
                return c1885100z2v;
            }
            return c1885100z2v2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABIgnoreCacheOnlyFirst$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1885100z2v c1885100z2v4 = ABIgnoreCacheOnlyFirst.LIZ;
            return ABIgnoreCacheOnlyFirst.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1893940zHB c1893940zHB = ABMLVideoImageCustomCache.LIZ;
            C1893940zHB c1893940zHB2 = (C1893940zHB) aBManager.getValueSafely(true, "fresco_ml_image_custom_cache", 31744, C1893940zHB.class, c1893940zHB);
            if (c1893940zHB2 == null) {
                C1893940zHB c1893940zHB3 = ABMLVideoImageCustomCache.LIZ;
                return c1893940zHB;
            }
            return c1893940zHB2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABMLVideoImageCustomCache$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1893940zHB c1893940zHB4 = ABMLVideoImageCustomCache.LIZ;
            return ABMLVideoImageCustomCache.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1891800zDj c1891800zDj = ABMaxMemoryCacheSize.LIZ;
            C1891800zDj c1891800zDj2 = (C1891800zDj) aBManager.getValueSafely(true, "image_memory_cache_config", 31744, C1891800zDj.class, c1891800zDj);
            if (c1891800zDj2 == null) {
                C1891800zDj c1891800zDj3 = ABMaxMemoryCacheSize.LIZ;
                return c1891800zDj;
            }
            return c1891800zDj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABMaxMemoryCacheSize$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1891800zDj c1891800zDj4 = ABMaxMemoryCacheSize.LIZ;
            return ABMaxMemoryCacheSize.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            SearchImageCustomCacheConfig searchImageCustomCacheConfig = ABSearchCustomCache.LIZ;
            SearchImageCustomCacheConfig searchImageCustomCacheConfig2 = (SearchImageCustomCacheConfig) aBManager.getValueSafely(true, "search_image_custom_config", 31744, SearchImageCustomCacheConfig.class, searchImageCustomCacheConfig);
            if (searchImageCustomCacheConfig2 == null) {
                SearchImageCustomCacheConfig searchImageCustomCacheConfig3 = ABSearchCustomCache.LIZ;
                return searchImageCustomCacheConfig;
            }
            return searchImageCustomCacheConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABSearchCustomCache$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SearchImageCustomCacheConfig searchImageCustomCacheConfig4 = ABSearchCustomCache.LIZ;
            return ABSearchCustomCache.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            SharpInitConfig sharpInitConfig = ABSharpInitConfig.LIZ;
            SharpInitConfig sharpInitConfig2 = (SharpInitConfig) aBManager.getValueSafely(true, "fresco_sharp_init_config", 31744, SharpInitConfig.class, sharpInitConfig);
            if (sharpInitConfig2 == null) {
                SharpInitConfig sharpInitConfig3 = ABSharpInitConfig.LIZ;
                return sharpInitConfig;
            }
            return sharpInitConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABSharpInitConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SharpInitConfig sharpInitConfig4 = ABSharpInitConfig.LIZ;
            return ABSharpInitConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z;
        double prefetchInterceptorUploadRate = AwemeDitoSettings.LIZ().getPrefetchInterceptorUploadRate();
        if (prefetchInterceptorUploadRate > 0.0d && new SecureRandom().nextDouble() <= prefetchInterceptorUploadRate) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return (PoiSearchApiManager.PoiSearchApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new PoiConnectMonitorInterceptor()).build().create(PoiSearchApiManager.PoiSearchApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1880950ywE[] c1880950ywEArr = AlbumImportConfig.LIZ;
            C1880950ywE[] c1880950ywEArr2 = (C1880950ywE[]) aBManager.getValueSafely(true, "album_import_config", 31744, C1880950ywE[].class, c1880950ywEArr);
            if (c1880950ywEArr2 != null) {
                return c1880950ywEArr2;
            }
            return c1880950ywEArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.AlbumImportConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return AlbumImportConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        HashSet hashSet = new HashSet();
        for (C1880950ywE c1880950ywE : (C1880950ywE[]) AlbumImportConfig.LIZIZ.getValue()) {
            String strLIZ = c1880950ywE.LIZ();
            if (strLIZ != null && strLIZ.length() != 0 && Build.VERSION.SDK_INT >= c1880950ywE.LIZIZ()) {
                hashSet.add(strLIZ);
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1880960ywF[] c1880960ywFArr = AlbumPreviewImportConfig.LIZ;
            C1880960ywF[] c1880960ywFArr2 = (C1880960ywF[]) aBManager.getValueSafely(true, "album_preview_import_config", 31744, C1880960ywF[].class, c1880960ywFArr);
            if (c1880960ywFArr2 != null) {
                if (c1880960ywFArr2.length != 0) {
                    return c1880960ywFArr2;
                }
                return c1880960ywFArr;
            }
            return c1880960ywFArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.AlbumPreviewImportConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return AlbumPreviewImportConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        HashSet hashSet = new HashSet();
        C1880960ywF[] c1880960ywFArr = AlbumPreviewImportConfig.LIZ;
        for (C1880960ywF c1880960ywF : (C1880960ywF[]) AlbumPreviewImportConfig.LIZIZ.getValue()) {
            String strLIZ = c1880960ywF.LIZ();
            if (strLIZ != null && strLIZ.length() != 0 && Build.VERSION.SDK_INT >= c1880960ywF.LIZIZ()) {
                hashSet.add(strLIZ);
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Set<DeferredReleaser.Releasable> set = AsyncDeferredReleaser.LIZ;
        Iterator<DeferredReleaser.Releasable> it = AsyncDeferredReleaser.LIZ.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        Set<DeferredReleaser.Releasable> set2 = AsyncDeferredReleaser.LIZ;
        AsyncDeferredReleaser.LIZ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        boolean z = false;
        if (((Boolean) OneClickFilmSpeedUpAll.LIZ.getValue()).booleanValue() && ABManager.getInstance().getBooleanValue(true, "oneclick_film_filter_AIGC", 31744, false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new AlbumAutoFilmPerformanceMob(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0, CollectionsKt__CollectionsKt.emptyList(), 0, -1, -1000, -1, 0, null, 0, 0, 0, 0, 0, -1L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C1877050ypw c1877050ypw = (C1877050ypw) ABManager.getInstance().getValueSafely(true, "general_post_fetch_category_config", 31744, C1877050ypw.class, GeneralPostFetchCategoryConfig.LIZ);
        if (c1877050ypw == null) {
            return new C1877050ypw(44632L, "mix", 60);
        }
        return c1877050ypw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        FeatureAnalysisRecommendConfig featureAnalysisRecommendConfig = new FeatureAnalysisRecommendConfig();
        C1875350ynC c1875350ynC = new C1875350ynC();
        c1875350ynC.LIZLLL = featureAnalysisRecommendConfig;
        c1875350ynC.LJ = featureAnalysisRecommendConfig;
        c1875350ynC.LJI = featureAnalysisRecommendConfig;
        c1875350ynC.LJFF = featureAnalysisRecommendConfig;
        c1875350ynC.LIZ = new InterfaceC1094830eUI() { // from class: X.0eV7
            @Override // X.InterfaceC1094830eUI
            public final ArrayList<String> LIZIZ() {
                if (((Boolean) LocalFeatureAnalysisVeC3Experiment.LIZ.getValue()).booleanValue()) {
                    ArrayList<String> arrayList = new ArrayList<>();
                    Intrinsics.checkNotNullParameter(this, "this");
                    arrayList.addAll(C1776090wD6.LIZ);
                    arrayList.add("tt_c3_cls");
                    return arrayList;
                }
                Intrinsics.checkNotNullParameter(this, "this");
                return C1776090wD6.LIZ;
            }
        };
        c1875350ynC.LJFF = featureAnalysisRecommendConfig;
        return new RecommendImpl(c1875350ynC.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        GenericTemplate genericTemplate = new GenericTemplate(null);
        CKGenericTemplateModel cKGenericTemplateModel = new CKGenericTemplateModel(null, null, -1L, 0L, null, null, null, null, null, null, -1, "", null);
        cKGenericTemplateModel.setTemplate_id(AppCoverGenericTemplateService.LIZIZ);
        genericTemplate.setGenericTemplateModel(cKGenericTemplateModel);
        return genericTemplate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        GenericTemplate genericTemplate = new GenericTemplate(null);
        CKGenericTemplateModel cKGenericTemplateModel = new CKGenericTemplateModel(null, null, -1L, 0L, null, null, null, null, null, null, -1, "", null);
        cKGenericTemplateModel.setTemplate_id(AppGenericTemplateService.LIZIZ);
        genericTemplate.setGenericTemplateModel(cKGenericTemplateModel);
        return genericTemplate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        final ArrayList arrayList = new ArrayList();
        TmplConvConfig.LJIIJJI.getClass();
        if (C1886500z5B.LIZ()) {
            arrayList.add(new AbstractC1886330z4u() { // from class: X.0z5C
                @Override // X.AbstractC1886330z4u
                public final String LIZIZ() {
                    return "tmpl_conv_middle_spend";
                }

                @Override // X.AbstractC1886330z4u
                public final void LIZ(C1886380z4z c1886380z4z, ImageUrlParser imageUrlParser) {
                    C1886280z4p c1886280z4p;
                    List<C1886420z53> listLIZJ;
                    C404260FmP c404260FmP;
                    Intrinsics.checkNotNullParameter(imageUrlParser, "imageUrlParser");
                    C1886500z5B c1886500z5B = TmplConvConfig.LJIIJJI;
                    c1886500z5B.getClass();
                    if (C1886500z5B.LIZ() && imageUrlParser.LIZ.length() != 0) {
                        C974050bLU c974050bLU = TmplConvConfig.LJIILJJIL;
                        KProperty<?>[] kPropertyArr = C1886500z5B.LIZ;
                        C404260FmP c404260FmP2 = (C404260FmP) c974050bLU.getValue(c1886500z5B, kPropertyArr[2]);
                        if (c404260FmP2 == null || (listLIZJ = c404260FmP2.LIZJ()) == null || listLIZJ.isEmpty() || ((c404260FmP = (C404260FmP) c974050bLU.getValue(c1886500z5B, kPropertyArr[2])) != null && C1886430z54.LIZIZ(c404260FmP, c1886380z4z, null))) {
                            try {
                                ECImageXUrlEditorImpl eCImageXUrlEditorImplLIZJ = LIZJ(c1886380z4z, imageUrlParser);
                                if (c1886380z4z != null && (c1886380z4z instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) c1886380z4z) != null) {
                                    c1886280z4p.LJJ = eCImageXUrlEditorImplLIZJ;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ima2.tmp1.tmp2", "oh", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                }

                public static ECImageXUrlEditorImpl LIZJ(C1886380z4z c1886380z4z, ImageUrlParser imageUrlParser) {
                    String str;
                    List<C404280FmR> list;
                    TmplConvConfig tmplConvConfig;
                    List<C404350FmY> listLJ;
                    Object next;
                    TmplConvConfig tmplConvConfigLIZIZ;
                    HashMap<String, C404190FmI> mapLIZIZ;
                    C404190FmI c404190FmILIZ;
                    HashMap<String, Object> mapLIZLLL;
                    TmplConvConfig tmplConvConfigLIZIZ2;
                    HashMap<String, C404190FmI> mapLIZIZ2;
                    C404190FmI c404190FmI;
                    TmplConvConfig tmplConvConfigLIZIZ3;
                    HashMap<String, C404190FmI> mapLIZIZ3;
                    C404190FmI c404190FmI2;
                    InterfaceC404310FmU interfaceC404310FmU;
                    Intrinsics.checkNotNullParameter(imageUrlParser, "imageUrlParser");
                    ECImageXUrlEditorImpl eCImageXUrlEditorImpl = new ECImageXUrlEditorImpl(c1886380z4z, imageUrlParser, imageUrlParser.LIZ);
                    if (!eCImageXUrlEditorImpl.LIZLLL && eCImageXUrlEditorImpl.LIZJ.LJIL) {
                        C1886500z5B c1886500z5B = TmplConvConfig.LJIIJJI;
                        c1886500z5B.getClass();
                        if (TmplConvConfig.LJIIZILJ.getValue().booleanValue()) {
                            String serviceId = eCImageXUrlEditorImpl.getServiceId();
                            InterfaceC404300FmT interfaceC404300FmT = eCImageXUrlEditorImpl.LJI.LJII;
                            if (serviceId != null && interfaceC404300FmT != null && (interfaceC404300FmT instanceof InterfaceC404220FmL)) {
                                InterfaceC404320FmV interfaceC404320FmV = (InterfaceC404320FmV) interfaceC404300FmT;
                                if (interfaceC404320FmV != null && (!(interfaceC404300FmT instanceof InterfaceC404310FmU) || (interfaceC404310FmU = (InterfaceC404310FmU) interfaceC404300FmT) == null || C1886430z54.LIZIZ(interfaceC404310FmU, c1886380z4z, eCImageXUrlEditorImpl))) {
                                    String strLIZIZ = interfaceC404320FmV.LIZIZ();
                                    String strLIZIZ2 = interfaceC404320FmV.LIZIZ();
                                    if (strLIZIZ2 != null && (tmplConvConfigLIZIZ3 = c1886500z5B.LIZIZ()) != null && (mapLIZIZ3 = tmplConvConfigLIZIZ3.LIZIZ()) != null && (c404190FmI2 = mapLIZIZ3.get(strLIZIZ2)) != null && strLIZIZ != null && strLIZIZ.length() != 0) {
                                        eCImageXUrlEditorImpl.LJIILLIIL(serviceId, strLIZIZ, c404190FmI2);
                                    }
                                }
                            } else if (interfaceC404300FmT instanceof C404210FmK) {
                                C404210FmK c404210FmK = (C404210FmK) interfaceC404300FmT;
                                String strLIZIZ3 = c404210FmK.LIZIZ();
                                String strLIZLLL = c404210FmK.LIZIZ.LIZLLL();
                                if (strLIZIZ3 != null && (tmplConvConfigLIZIZ2 = c1886500z5B.LIZIZ()) != null && (mapLIZIZ2 = tmplConvConfigLIZIZ2.LIZIZ()) != null && (c404190FmI = mapLIZIZ2.get(strLIZIZ3)) != null && strLIZLLL != null && strLIZLLL.length() != 0 && strLIZIZ3.length() > 0) {
                                    eCImageXUrlEditorImpl.LJIILLIIL(strLIZLLL, strLIZIZ3, c404190FmI);
                                }
                            } else if (interfaceC404300FmT instanceof C404230FmM) {
                                C404230FmM c404230FmM = (C404230FmM) interfaceC404300FmT;
                                String strLIZIZ4 = c404230FmM.LIZIZ();
                                String strLJFF = c404230FmM.LJFF();
                                if (strLIZIZ4 != null && (tmplConvConfigLIZIZ = c1886500z5B.LIZIZ()) != null && (mapLIZIZ = tmplConvConfigLIZIZ.LIZIZ()) != null && (c404190FmILIZ = mapLIZIZ.get(strLIZIZ4)) != null && (((mapLIZLLL = c404230FmM.LIZLLL()) == null || mapLIZLLL.isEmpty() || (c404190FmILIZ = C404190FmI.LIZ(c404190FmILIZ, c404230FmM.LIZLLL())) != null) && strLJFF != null && strLJFF.length() != 0 && strLIZIZ4.length() > 0)) {
                                    eCImageXUrlEditorImpl.LJIILLIIL(strLJFF, strLIZIZ4, c404190FmILIZ);
                                }
                            }
                        }
                        if (TmplConvConfig.LJIJ.getValue().booleanValue() && (tmplConvConfig = (TmplConvConfig) TmplConvConfig.LJIILIIL.getValue(c1886500z5B, C1886500z5B.LIZ[1])) != null && (listLJ = tmplConvConfig.LJ()) != null) {
                            Iterator<T> it = listLJ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (C1886430z54.LIZIZ((C404350FmY) next, c1886380z4z, eCImageXUrlEditorImpl)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C404350FmY c404350FmY = (C404350FmY) next;
                            if (c404350FmY != null) {
                                eCImageXUrlEditorImpl.LJIILL(c404350FmY.LIZIZ(eCImageXUrlEditorImpl.getFormat()));
                            }
                        }
                        C971370bHA c971370bHA = ImageXModifyConfig.LJIIIIZZ;
                        c971370bHA.getClass();
                        C969310bDq<ImageXModifyConfig> value = ImageXModifyConfig.LJIIJ.getValue(c971370bHA, C971370bHA.LIZ[0]);
                        if (value != null) {
                            ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(eCImageXUrlEditorImpl, 1);
                            Collection<C404280FmR> collectionLIZIZ = value.LIZIZ();
                            if (collectionLIZIZ != null) {
                                for (C404280FmR c404280FmR : collectionLIZIZ) {
                                    if (C1886430z54.LIZIZ(c404280FmR, c1886380z4z, eCImageXUrlEditorImpl)) {
                                        aLambdaS907S0100000_23.invoke(c404280FmR);
                                    }
                                }
                            }
                            Map<String, List<T>> mapLIZJ = value.LIZJ();
                            if (mapLIZJ != 0 && !mapLIZJ.isEmpty() && c1886380z4z != null && (str = c1886380z4z.LIZ) != null && str.length() != 0 && (list = (List) value.LIZJ().get(str)) != null) {
                                for (C404280FmR c404280FmR2 : list) {
                                    if (C1886430z54.LIZIZ(c404280FmR2, c1886380z4z, eCImageXUrlEditorImpl)) {
                                        aLambdaS907S0100000_23.invoke(c404280FmR2);
                                    }
                                }
                            }
                            Collection<C404280FmR> collectionLIZ = value.LIZ();
                            if (collectionLIZ != null) {
                                for (C404280FmR c404280FmR3 : collectionLIZ) {
                                    if (C1886430z54.LIZIZ(c404280FmR3, c1886380z4z, eCImageXUrlEditorImpl)) {
                                        aLambdaS907S0100000_23.invoke(c404280FmR3);
                                    }
                                }
                            }
                        }
                    }
                    eCImageXUrlEditorImpl.LJIIZILJ();
                    eCImageXUrlEditorImpl.LIZLLL = true;
                    return eCImageXUrlEditorImpl;
                }
            });
        }
        C1886450z56.LIZ.getClass();
        if (C1886450z56.LIZJ) {
            arrayList.add(new C1886450z56());
        }
        return new InterfaceC1886340z4v(arrayList) { // from class: X.0z4w
            public final AbstractC1886330z4u[] LIZ;

            @Override // X.InterfaceC1886340z4v
            public final AbstractC1886330z4u[] LIZ() {
                return this.LIZ;
            }

            {
                this.LIZ = (AbstractC1886330z4u[]) arrayList.toArray(new AbstractC1886330z4u[0]);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        String ectagTemplateUrl;
        SlcEnvInfo envInfo;
        boolean z = ECTagLiveLoader.LJII;
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null && (envInfo = config.getEnvInfo()) != null) {
            ectagTemplateUrl = envInfo.getEctagTemplateUrl();
        } else {
            ectagTemplateUrl = null;
        }
        String strLJIILL = C0DZ4.LJIILL(ectagTemplateUrl);
        if (strLJIILL == null) {
            strLJIILL = "";
        }
        return new SlcTemplatePreloadInfo("ectag", strLJIILL, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Context context = C1874850ymO.LIZ;
        Intrinsics.checkNotNull(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("db_photos_");
        sb.append("template");
        sb.append(".db");
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, AppDatabase.class, StringBuilderCache.release(sb));
        builderDatabaseBuilder.fallbackToDestructiveMigration();
        RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "databaseBuilder(\n       …\n                .build()");
        C1875690ynk c1875690ynk = new C1875690ynk((AppDatabase) roomDatabaseBuild);
        c1875690ynk.init();
        return c1875690ynk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new SlcElement("ECTag", null, null, null, null, null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("flex_shrink", 0)), null, null, null, null, null, null, new SlcBindInfo(MapsKt__MapsKt.hashMapOf(TuplesKt.to("data", "data"), TuplesKt.to("tag_show_scene", "tag_show_scene"), TuplesKt.to("tag_show_page_position", "tag_show_page_position"), TuplesKt.to("track_params", "track_params")), MapsKt__MapsKt.hashMapOf(TuplesKt.to("height", "height")), 4092));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Settings(true, true, true, true, true, true, CollectionsKt__CollectionsKt.emptyList(), 20, SetsKt__SetsKt.setOf((Object[]) new String[]{"prefetch", "nsr", "snapshot", "cache", "streaming", "preload"}), LivePhotoEditExperiments.DEFAULT, 5, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), false, false, false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), false, 1500L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new Settings(true, true, true, true, true, true, CollectionsKt__CollectionsJVMKt.listOf("*"), 20, SetsKt__SetsKt.setOf((Object[]) new String[]{"prefetch", "nsr", "snapshot", "cache", "streaming", "preload"}), LivePhotoEditExperiments.DEFAULT, 5, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), true, false, false, true, true, true, CollectionsKt__CollectionsKt.emptyList(), false, 1500L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        try {
            IABParcelWrapperService.LIZ.getClass();
            IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
            ABReplaceImageHost.LIZ.getClass();
            ReplaceImageHostConfig replaceImageHostConfig = ABReplaceImageHost.LIZIZ;
            ReplaceImageHostConfig replaceImageHostConfig2 = (ReplaceImageHostConfig) iABParcelWrapperServiceLIZ.LIZIZ(false, ABReplaceImageHost.class, ReplaceImageHostConfig.class, replaceImageHostConfig);
            if (replaceImageHostConfig2 == null) {
                replaceImageHostConfig2 = (ReplaceImageHostConfig) ABManager.getInstance().getValueSafely(true, "replace_image_host", 31744, ReplaceImageHostConfig.class, replaceImageHostConfig);
                if (replaceImageHostConfig2 == null) {
                    return replaceImageHostConfig;
                }
            }
            return replaceImageHostConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABReplaceImageHost$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ABReplaceImageHost.LIZ.getClass();
            return ABReplaceImageHost.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0zYZ
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new GamecpUIList(context);
            }
        }, new Behavior() { // from class: X.0zYa
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new GamecpUIView(context);
            }
        }, new Behavior() { // from class: X.0zYb
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new GamecpUIView(context);
            }
        }, new Behavior() { // from class: X.0zYY
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new DownloadUIView(context);
            }
        }, new Behavior() { // from class: X.0zPR
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new GamecpPickerLynxView(context);
            }
        }, new Behavior() { // from class: X.0tmo
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new GameFeedVideoView(context);
            }
        }, new Behavior() { // from class: X.0zPU
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new GamecpWaveProgressLynxView(context);
            }
        }, new Behavior() { // from class: X.0zYX
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new GamecpCGLynxView(context);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        String[] strArrProvideExtraImageSuffixArray;
        Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf("png", "jpg", "jpeg", "bmp", "heif", LiveAudienceAvatarConfig.V1, "ico", "avif", "dng");
        FileAdapterUtils fileAdapterUtils = FileAdapterUtils.LIZ;
        fileAdapterUtils.getClass();
        FileAdapterUtils.IExtraImageMimeTypeProvider iExtraImageMimeTypeProvider = (FileAdapterUtils.IExtraImageMimeTypeProvider) FileAdapterUtils.LJIIIIZZ.getValue(fileAdapterUtils, FileAdapterUtils.LIZIZ[4]);
        if (iExtraImageMimeTypeProvider != null && (strArrProvideExtraImageSuffixArray = iExtraImageMimeTypeProvider.provideExtraImageSuffixArray()) != null) {
            for (String str : strArrProvideExtraImageSuffixArray) {
                setMutableSetOf.add(str);
            }
        }
        return (String[]) setMutableSetOf.toArray(new String[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new SlcElement("ECTag", null, null, null, null, null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("flex_shrink", 0)), null, null, null, null, null, null, new SlcBindInfo(MapsKt__MapsKt.hashMapOf(TuplesKt.to("data", "data"), TuplesKt.to("tag_show_scene", "tag_show_scene"), TuplesKt.to("tag_show_page_position", "tag_show_page_position"), TuplesKt.to("track_params", "track_params")), MapsKt__MapsKt.hashMapOf(TuplesKt.to("height", "height")), 4092));
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        Object value;
        Object value2;
        CommentSlicePreloadInfo commentSlicePreloadInfo = C1896870zLu.LIZ;
        Object hostSettings = C1896870zLu.LIZ;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_comment_slice_preload_info", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_comment_slice_preload_info", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_comment_slice_preload_info", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        List<SlcTemplatePreloadInfo> preloadList = ((CommentSlicePreloadInfo) hostSettings).getPreloadList();
        if (preloadList == null) {
            preloadList = C1896870zLu.LIZIZ;
        }
        return new SlcGeckoChannelPreloadInfo(preloadList, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0yp8] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0ypH] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0ypR] */
    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        C1876650ypI c1876650ypI = OneKeyComponents.LIZ;
        C1876650ypI c1876650ypI2 = null;
        if (c1876650ypI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c1876650ypI = null;
        }
        InterfaceC1875480ynP interfaceC1875480ynP = c1876650ypI.LIZ;
        C1876650ypI c1876650ypI3 = OneKeyComponents.LIZ;
        if (c1876650ypI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c1876650ypI3 = null;
        }
        InterfaceC1876460yoz interfaceC1876460yoz = c1876650ypI3.LIZIZ;
        C1876650ypI c1876650ypI4 = OneKeyComponents.LIZ;
        if (c1876650ypI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c1876650ypI4 = null;
        }
        InterfaceC1876500yp3 interfaceC1876500yp3 = c1876650ypI4.LIZLLL;
        Context context = C1874990ymc.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("db_photos_");
        sb.append("onekey");
        sb.append(".db");
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, cn.everphoto.core.cvinfo.cache.AppDatabase.class, StringBuilderCache.release(sb));
        builderDatabaseBuilder.fallbackToDestructiveMigration();
        cn.everphoto.core.cvinfo.cache.AppDatabase appDatabase = (cn.everphoto.core.cvinfo.cache.AppDatabase) builderDatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(appDatabase, "newInstance(...)");
        final C1776100wD7 c1776100wD7 = new C1776100wD7(interfaceC1875480ynP, interfaceC1876500yp3);
        ?? r10 = new InterfaceC1876750ypS() { // from class: X.0yp8
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.InterfaceC1876850ypc
            public final void LIZ() {
            }

            @Override // X.InterfaceC1876750ypS
            public final InterfaceC1876560yp9 LIZIZ() {
                return new InterfaceC1876560yp9() { // from class: X.0yp4
                    @Override // X.InterfaceC1876560yp9
                    public final void release() {
                    }

                    @Override // X.InterfaceC1876560yp9
                    public final List<MomentBean> LIZ(List<AssetCVBean> cvInfos) {
                        Intrinsics.checkNotNullParameter(cvInfos, "cvInfos");
                        ArrayList arrayList = (ArrayList) cvInfos;
                        if (arrayList.isEmpty()) {
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                        AssetCVBean assetCVBean = (AssetCVBean) arrayList.get(0);
                        C1876520yp5 c1876520yp5 = new C1876520yp5();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(cvInfos, 10));
                        Iterator<AssetCVBean> it = cvInfos.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(it.next().getAsset().getLocalId());
                        }
                        c1876520yp5.LIZ = arrayList2;
                        assetCVBean.getAsset().getResourcePath();
                        assetCVBean.getAsset().getWidth();
                        assetCVBean.getAsset().getHeight();
                        assetCVBean.getAsset().getOrientation();
                        assetCVBean.getCvInfo();
                        return CollectionsKt__CollectionsJVMKt.listOf(new MomentBean(c1876520yp5, assetCVBean, cvInfos));
                    }
                };
            }
        };
        C1876650ypI c1876650ypI5 = OneKeyComponents.LIZ;
        if (c1876650ypI5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            c1876650ypI2 = c1876650ypI5;
        }
        c1876650ypI2.LIZJ.LJIIIIZZ();
        C1876420yov c1876420yov = new C1876420yov(interfaceC1876460yoz, interfaceC1876460yoz, "smart_video");
        final InterfaceC1876850ypc[] interfaceC1876850ypcArr = {c1776100wD7, r10, c1876420yov};
        final ?? r1 = new InterfaceC674440QQt(interfaceC1876850ypcArr) { // from class: X.0ypR
            public final InterfaceC1876850ypc[] LIZ;

            @Override // X.InterfaceC674440QQt
            public final void LIZ() {
                for (InterfaceC1876850ypc interfaceC1876850ypc : this.LIZ) {
                    interfaceC1876850ypc.LIZ();
                }
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1876850ypcArr, "algorithmCreator");
                this.LIZ = interfaceC1876850ypcArr;
            }
        };
        InterfaceC1876660ypJ interfaceC1876660ypJ = (InterfaceC1876660ypJ) SingleContext.LIZ.getValue();
        final AssetCVInfoRepositoryImpl assetCVInfoRepositoryImpl = new AssetCVInfoRepositoryImpl(appDatabase, interfaceC1876660ypJ, interfaceC1876500yp3.LJIIIZ());
        final ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("Intelligent_Template");
        final OneKeySchedulerImpl oneKeySchedulerImpl = new OneKeySchedulerImpl(c1776100wD7, r10, c1876420yov, new Object(arrayListArrayListOf, assetCVInfoRepositoryImpl) { // from class: X.0ypH
            public final List<String> LIZ;
            public final InterfaceC1876700ypN LIZIZ;

            {
                Intrinsics.checkNotNullParameter(arrayListArrayListOf, "requirements");
                Intrinsics.checkNotNullParameter(assetCVInfoRepositoryImpl, "assetCVInfoRepository");
                this.LIZ = arrayListArrayListOf;
                this.LIZIZ = assetCVInfoRepositoryImpl;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayListArrayListOf, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MOMENT_UPGRADE_STATE_");
                sb2.append(strJoinToString$default);
                StringBuilderCache.release(sb2);
            }
        }, interfaceC1876660ypJ, assetCVInfoRepositoryImpl);
        return new InterfaceC674420QQr(r1, c1776100wD7, oneKeySchedulerImpl, assetCVInfoRepositoryImpl) { // from class: X.0ypK
            public final /* synthetic */ InterfaceC674440QQt LIZ;
            public final /* synthetic */ InterfaceC674380QQn LIZIZ;
            public final /* synthetic */ InterfaceC1876700ypN LIZJ;

            @Override // X.InterfaceC674420QQr
            public final InterfaceC674440QQt LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC674420QQr
            public final InterfaceC674380QQn scheduler() {
                return this.LIZIZ;
            }

            {
                this.LIZIZ = oneKeySchedulerImpl;
                this.LIZJ = assetCVInfoRepositoryImpl;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new SlcElement("ECTagGroup", null, null, null, null, null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("flex_shrink", 0)), null, null, null, null, null, null, new SlcBindInfo(MapsKt__MapsKt.hashMapOf(TuplesKt.to("tag_show_scene", "tag_show_scene"), TuplesKt.to("tag_show_page_position", "tag_show_page_position"), TuplesKt.to("tag_group_data", "tag_group_data"), TuplesKt.to("ignore_tags", "ignore_tags"), TuplesKt.to("tag_gap", "tag_gap"), TuplesKt.to("line_gap", "line_gap"), TuplesKt.to("max_line", "max_line"), TuplesKt.to("adapt_height", "adapt_height"), TuplesKt.to("track_params", "track_params")), null, 4094));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS335S0000000_37 aFLambdaS335S0000000_37) {
        return new SlcElement("ECTagGroup", null, null, null, null, null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("flex_shrink", 0)), null, null, null, null, null, null, new SlcBindInfo(MapsKt__MapsKt.hashMapOf(TuplesKt.to("tag_show_scene", "tag_show_scene"), TuplesKt.to("tag_show_page_position", "tag_show_page_position"), TuplesKt.to("tag_group_data", "tag_group_data"), TuplesKt.to("ignore_tags", "ignore_tags"), TuplesKt.to("tag_gap", "tag_gap"), TuplesKt.to("line_gap", "line_gap"), TuplesKt.to("max_line", "max_line"), TuplesKt.to("adapt_height", "adapt_height"), TuplesKt.to("track_params", "track_params")), null, 4094));
    }
}
