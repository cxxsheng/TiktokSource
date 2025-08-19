package com.ss.android.ugc.aweme.services;

import X.C0G9Z;
import X.C0GNS;
import X.C0JX0;
import X.C0JX1;
import X.C0JX2;
import X.C0JX3;
import X.C0JX4;
import X.C0JX5;
import X.C0JX6;
import X.C0JX7;
import X.InterfaceC497690JWy;
import X.InterfaceC497700JWz;
import android.content.Context;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.IAICreationService;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitListener;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService;
import com.ss.android.ugc.aweme.services.audio.IAudioModelService;
import com.ss.android.ugc.aweme.services.clonex.ICloneXService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.comment.ICommentInfiniService;
import com.ss.android.ugc.aweme.services.composer.IComposerSchemaService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.cutvideo.CutVideoServiceDefault;
import com.ss.android.ugc.aweme.services.cutvideo.ICutVideoService;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.services.effect.IEffectSdkService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.IAVInnerPushService;
import com.ss.android.ugc.aweme.services.external.IAVLocalMediaService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.IAVTypeFaceService;
import com.ss.android.ugc.aweme.services.external.ICameraLayoutService;
import com.ss.android.ugc.aweme.services.external.ICaoService;
import com.ss.android.ugc.aweme.services.external.IChallengeService;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService;
import com.ss.android.ugc.aweme.services.external.IECommerceIMService;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.services.external.IFeedbackService;
import com.ss.android.ugc.aweme.services.external.IGrootService;
import com.ss.android.ugc.aweme.services.external.IIMService;
import com.ss.android.ugc.aweme.services.external.IImageService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.services.external.IInitTaskService;
import com.ss.android.ugc.aweme.services.external.IInteractFloatWindowService;
import com.ss.android.ugc.aweme.services.external.ILegacyService;
import com.ss.android.ugc.aweme.services.external.IMainEntranceService;
import com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService;
import com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService;
import com.ss.android.ugc.aweme.services.external.IQrCodeService;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.external.ISingleCreationService;
import com.ss.android.ugc.aweme.services.external.ISocialExpressService;
import com.ss.android.ugc.aweme.services.external.IStickPointVideoService;
import com.ss.android.ugc.aweme.services.external.ISyntheticService;
import com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.ability.ILargeTransactionService;
import com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService;
import com.ss.android.ugc.aweme.services.external.ability.IOpenPlatformRecordEventService;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkInitService;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService;
import com.ss.android.ugc.aweme.services.external.ecom.IShareCommodityService;
import com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService;
import com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService;
import com.ss.android.ugc.aweme.services.external.miniapp.IExternalMiniAppService;
import com.ss.android.ugc.aweme.services.external.model.IAVModelService;
import com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.watermark.IAvWaterMarkService;
import com.ss.android.ugc.aweme.services.familiar.IAVExternalFamiliarService;
import com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService;
import com.ss.android.ugc.aweme.services.localtest.ILocalTestService;
import com.ss.android.ugc.aweme.services.moments.IMomentsService;
import com.ss.android.ugc.aweme.services.recording.ILandingRecordService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.services.recording.IStoryMaskCameraService;
import com.ss.android.ugc.aweme.services.share_story.IShareStoryService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.push.AIGCDraftInnerPushHandler;
import com.ss.android.ugc.aweme.services.social.push.AsyncEffectInnerPushHandler;
import com.ss.android.ugc.aweme.services.social.push.DownloadInnerPushHandler;
import com.ss.android.ugc.aweme.services.social.push.PastMemoryInnerPushHandler;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2;
import com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService;
import com.ss.android.ugc.aweme.services.template.IGenericTemplateService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.services.video.IEffectCacheManager;
import com.ss.android.ugc.aweme.services.video.ISicilyCacheManager;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.sticker.IStickerViewService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public interface IExternalService {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* loaded from: classes2.dex */
    public interface ServiceLoadCallback {

        public static final class DefaultImpls {
            public static void onDismiss(ServiceLoadCallback serviceLoadCallback) {
            }

            public static void onFailed(ServiceLoadCallback serviceLoadCallback) {
            }

            public static void onOK(ServiceLoadCallback serviceLoadCallback) {
            }
        }

        void onDismiss();

        void onFailed();

        void onLoad(AsyncAVService asyncAVService, long j);

        void onOK();
    }

    IABTestService abTestService();

    IAbilityService abilityService();

    InterfaceC497690JWy accountService();

    IAICreationQueueService aiCreationQueueService();

    IAICreationService aiCreationService();

    C0JX3 aigcDraftService();

    IAIGCLoraService aigcLoraService();

    C0GNS aigcPerfMonitorService();

    C0JX2 aigcStickerService();

    C0JX0 albumService();

    void asyncService(Context context, String str, ServiceLoadCallback serviceLoadCallback);

    void asyncService(String str, ServiceLoadCallback serviceLoadCallback);

    void asyncServiceForMainRecordService(Context context, String str, ServiceLoadCallback serviceLoadCallback);

    void asyncServiceWithActivity(Context context, String str, ServiceLoadCallback serviceLoadCallback);

    void asyncServiceWithOutPanel(String str, ServiceLoadCallback serviceLoadCallback);

    IAudioModelService audioModelService();

    IAVInnerPushService avInnerPushService();

    IBenchmarkInitService benchmarkInitService();

    IBenchmarkService benchmarkService();

    IAvExternalJsBridgeService bridgeService();

    ICameraLayoutService cameraLayoutService();

    ICaoService caoService();

    IChallengeService challengeService();

    IActivityNameService classnameService();

    ICloneXService cloneXService();

    ICloseFriendsExternalService closeFriendsExternalService();

    ICloudAlbumService cloudAlbumService();

    ICommentInfiniService commentInfiniService();

    ICommentService commentService();

    InterfaceC497700JWz commerceService();

    IComposerSchemaService composerSchemaService();

    IComposerService composerService();

    IConfigService configService();

    C0G9Z creativeCollectService();

    IDownloadVideoService downloadVideoService();

    IAVDraftService draftService();

    IDuetAndDuetSingService duetAndDuetSingService();

    C0JX4 dynamicRecordService();

    IECommerceIMService ecommerceIMService();

    IEffectCacheManager effectCacheManager();

    IEffectSdkService effectSdkService();

    IAVExternalFamiliarService externalFamiliarService();

    IFeedbackService feedbackService();

    IAVFilterService filterService();

    IGeneralPostService generalPostService();

    IGenericTemplateService genericTemplateService();

    ICutVideoService getCutVideoService();

    IEffectFetchService getEffectFetchService();

    String getEffectSDKVersion();

    IGrootService grootService();

    IIMService imService();

    IImageService imageService();

    IExternalImageTemplateService imageTemplateService(String str);

    IInfoService infoService();

    void initDownloadableModelSupport();

    IInitTaskService initService();

    IInteractFloatWindowService interactFloatWindowService();

    ILandingRecordService landingRecordService();

    ILargeTransactionService largeTransactionService();

    ILegacyService legacyService();

    ILocalLifeService localLifeService();

    IAVLocalMediaService localMediaService();

    ILocalTestService localTestService();

    IMainEntranceService mainEntranceService();

    IMemoriesService memoriesService();

    IExternalMiniAppService miniAppService();

    IAVModelService modelService();

    IMomentsService momentsService();

    IAVMonitorService monitorService();

    IMultiMediaSDKService multiMediaSDKService();

    C0JX7 networkService();

    IOpenPhotoNextService openGotoNextService();

    IOpenPlatformRecordEventService openPlatformRecordEventService();

    C0JX6 performanceMonitorService();

    IPitayaFlashMobRedPacketService pitayaRedPacketService();

    IPixelPlasticService pixelPlasticService();

    IPublishPrivacyPermissionBizService publishPrivacyPermissionService();

    IAVPublishService publishService();

    IPublishVideoToolsService publishVideoToolsService();

    IQrCodeService qrCodeService();

    C0JX1 recommendFrameService();

    IRecordPageFragmentService recordPageFragmentService();

    IRecordWatchService recordWatchService();

    IRedPacketVideoService redPacketVideoService();

    IScanExtService scanService();

    void setStartLivePageSize2Camera(int i);

    IShareCommodityService shareCommodityService();

    IShareStoryService shareStoryService();

    ISicilyCacheManager sicilyCacheManager();

    ISingleCreationService singleCreationService();

    ISmartVideoAnchorService smartVideoAnchorService();

    ISocialBrandService socialBrandService();

    ISocialExpressService socialExpressService();

    ISpecialPlusService specialPlusService();

    ISpecialPlusServiceV2 specialPlusServiceV2();

    IStickPointVideoService stickPointService();

    IStickerViewService stickerViewService();

    IStoryMaskCameraService storyMaskCameraService();

    IStoryService storyService();

    ISuperEntranceService superEntranceService();

    ISyntheticService syntheticService();

    IAVTypeFaceService typeFaceService();

    IVEPluginService vePluginService();

    IVESdkServiceForMiniApp veSdkServiceForMiniApp(String str);

    IVegaCacheManager vegaCacheManager();

    @Deprecated(message = "请使用composerService")
    IVideoComposerService videoComposerService();

    C0JX5 videoFeaturesService();

    IAvWaterMarkService waterMarkService();

    /* loaded from: classes44.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final Lazy<ExternalServiceDefault> DEFAULT_IMPL$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(394));
        public static final Function0<IExternalService> DEFAULT_IMPL_PROVIDER = AFLambdaS346S0000000_48.get$arr$(576);
        public static Function0<? extends IExternalService> provider;

        public final IExternalService getOrDefault() {
            return getOrDefault$default(this, null, 1, null);
        }

        public final Function0<IExternalService> getProvider() {
            return provider;
        }

        public final AsyncService<IExternalService> asyncSpi() {
            return asyncSpi(null);
        }

        public final AsyncService<IExternalService> asyncSpiWithDouyinOS() {
            return asyncSpiWithDouyinOS(null);
        }

        public final IExternalService getOrElse() {
            return getOrElse(DEFAULT_IMPL_PROVIDER);
        }

        public final LoadPluginFuture loadPlugin() {
            return ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null);
        }

        public final IExternalService ensureReady() {
            return asyncSpi(null).ensureReady();
        }

        public final IExternalService getDEFAULT_IMPL() {
            return DEFAULT_IMPL$delegate.getValue();
        }

        public final boolean isInjected() {
            if ($$INSTANCE.getOrNull() != null) {
                return true;
            }
            return false;
        }

        public final LoadPluginFuture loadPluginWithDouyinOS() {
            return DOUYINOSPluginLoaderDefaultImpl.createDOUYINOSPluginLoaderbyMonsterPlugin(false).loadPluginWithDouyinOS();
        }

        public final AsyncService<IExternalService> asyncSpiIfInstalled() {
            if (!OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled("m.l.plugin.tools_plugin")) {
                return null;
            }
            return asyncSpi(null);
        }

        public final AsyncService<IExternalService> asyncSpiIfLoaded() {
            if (!OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginLoaded("m.l.plugin.tools_plugin")) {
                return null;
            }
            return asyncSpi(null);
        }

        public final IExternalService getOrNull() {
            IExternalService iExternalServiceInvoke;
            Function0<? extends IExternalService> function0 = provider;
            if (function0 == null || (iExternalServiceInvoke = function0.invoke()) == null) {
                return (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
            }
            return iExternalServiceInvoke;
        }

        public final void registerInnerPushHandlers() {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbsBaseInnerPushHandler[]{new PastMemoryInnerPushHandler(), new AsyncEffectInnerPushHandler(""), new AIGCDraftInnerPushHandler(null, null), new DownloadInnerPushHandler(null, null)});
            IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.registerInnerPushHandler((AbsBaseInnerPushHandler) it.next());
            }
        }

        public final void setProvider(Function0<? extends IExternalService> function0) {
            provider = function0;
        }

        public final AsyncService<IExternalService> asyncSpi(Context context) {
            return ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
        }

        public final AsyncService<IExternalService> asyncSpiWithDouyinOS(Context context) {
            return DOUYINOSPluginLoaderDefaultImpl.createDOUYINOSPluginLoaderbyMonsterPlugin(false).asyncSpiWithDouyinOS(context);
        }

        public final void runOnReady(Function1<? super IExternalService, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            tryInitialize(new ALambdaS896S0100000_12((Function1) block, (Function1<? super Long, Unit>) 765));
        }

        public final IExternalService getOrDefault(Function0<? extends IExternalService> defaultProvider) {
            IExternalService iExternalServiceInvoke;
            Intrinsics.checkNotNullParameter(defaultProvider, "defaultProvider");
            Function0<? extends IExternalService> function0 = provider;
            if (function0 == null || (iExternalServiceInvoke = function0.invoke()) == null) {
                return (IExternalService) ServiceManagerExt.getOrElse(IExternalService.class, defaultProvider);
            }
            return iExternalServiceInvoke;
        }

        public final IExternalService getOrElse(Function0<? extends IExternalService> defaultProvider) {
            IExternalService iExternalServiceInvoke;
            Intrinsics.checkNotNullParameter(defaultProvider, "defaultProvider");
            Function0<? extends IExternalService> function0 = provider;
            if (function0 == null || (iExternalServiceInvoke = function0.invoke()) == null) {
                return (IExternalService) ServiceManagerExt.getOrElse(IExternalService.class, defaultProvider);
            }
            return iExternalServiceInvoke;
        }

        public final void onPostLoaded(final Function1<? super IExternalService, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            IExternalService orNull = getOrNull();
            if (orNull != null) {
                block.invoke(orNull);
            } else {
                ServiceManagerExt.registerPluginInitListener("m.l.plugin.tools_plugin", new IPluginInitListener() { // from class: com.ss.android.ugc.aweme.services.IExternalService$Companion$onPostLoaded$1
                    @Override // com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitListener
                    public void onAfterInit() {
                        block.invoke(AVExternalServiceImpl.LIZ());
                    }
                });
            }
        }

        public final void tryInitialize(final Function1<? super IExternalService, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            IExternalService orNull = getOrNull();
            if (orNull != null) {
                block.invoke(orNull);
            } else {
                ServiceManagerExt.registerPluginInitializer("m.l.plugin.tools_plugin", new IPluginInitializer() { // from class: com.ss.android.ugc.aweme.services.IExternalService$Companion$tryInitialize$1
                    @Override // com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer
                    public void init() {
                        block.invoke(AVExternalServiceImpl.LIZ());
                    }
                });
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IExternalService getOrDefault$default(Companion companion, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                function0 = DEFAULT_IMPL_PROVIDER;
            }
            return companion.getOrDefault(function0);
        }
    }

    public static final class DefaultImpls {
        public static IBenchmarkInitService benchmarkInitService(IExternalService iExternalService) {
            return new IBenchmarkInitService() { // from class: X.0JXI
                @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkInitService
                public final LegoComponent getBenchmarkInitComponent() {
                    return new LegoRequest() { // from class: com.ss.android.ugc.aweme.utils.DynamicDowngradeUtils$getDefaultBenchmarkInitService$1$getBenchmarkInitComponent$1
                        @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
                        public final /* synthetic */ Worker.Result doWork() {
                            return LegoRequest.CC.$default$doWork(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Condition getCondition() {
                            return LegoRequest.CC.$default$getCondition(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ int getPriority() {
                            return LegoRequest.CC.$default$getPriority(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ResourceType getResourceType() {
                            return ResourceType.REMOTE_IO;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ScheduleType getScheduleType() {
                            return LegoRequest.CC.$default$getScheduleType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Worker getWorker() {
                            LegoComponent.CC.$default$getWorker(this);
                            return this;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoRequest
                        public final void request(Context context, boolean z) {
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final int targetProcess() {
                            return 233832311;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ TriggerType triggerType() {
                            return TriggerType.TASK_BOOT_FINISH;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final String key() {
                            return "";
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoRequest
                        public final RequestType type() {
                            return RequestType.NORMAL;
                        }
                    };
                }
            };
        }

        public static ICutVideoService getCutVideoService(IExternalService iExternalService) {
            return new CutVideoServiceDefault();
        }
    }
}
