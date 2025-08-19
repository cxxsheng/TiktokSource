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
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.IAICreationService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService;
import com.ss.android.ugc.aweme.services.IExternalService;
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
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2;
import com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService;
import com.ss.android.ugc.aweme.services.template.IGenericTemplateService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.services.video.IEffectCacheManager;
import com.ss.android.ugc.aweme.services.video.ISicilyCacheManager;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.aweme.sticker.IStickerViewService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ExternalServiceDefault implements IExternalService {
    public final StubAllServices allServices = new StubAllServices();
    public final ExternalServiceDefault$defaultSCService$1 defaultSCService = new ISingleCreationService() { // from class: com.ss.android.ugc.aweme.services.ExternalServiceDefault$defaultSCService$1
        @Override // com.ss.android.ugc.aweme.services.external.ISingleCreationService
        public void closePage(Activity activity, SCreationPageTag tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        @Override // com.ss.android.ugc.aweme.services.external.ISingleCreationService
        public void finishVideoRecordNewActivityCompat(Activity activity) {
        }

        @Override // com.ss.android.ugc.aweme.services.external.ISingleCreationService
        public LifecycleOwner getLifecycleOwnerCompat(LifecycleOwner lifecycleOwner) {
            return lifecycleOwner;
        }

        @Override // com.ss.android.ugc.aweme.services.external.ISingleCreationService
        public boolean isRecordPageCompat(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return false;
        }

        @Override // com.ss.android.ugc.aweme.services.external.ISingleCreationService
        @Deprecated(message = "请使用getLifecycleOwnerCompat", replaceWith = @ReplaceWith(expression = "getLifecycleOwnerCompatV1(lifecycleOwner)", imports = {}))
        public LifecycleOwner getLifecycleOwnerCompatV1(LifecycleOwner lifecycleOwner) {
            return ISingleCreationService.DefaultImpls.getLifecycleOwnerCompatV1(this, lifecycleOwner);
        }

        @Override // com.ss.android.ugc.aweme.services.external.ISingleCreationService
        @Deprecated(message = "请使用getViewModelProviderCompat", replaceWith = @ReplaceWith(expression = "getViewModelProviderCompatV1(activity)", imports = {}))
        public ViewModelProvider getViewModelProviderCompatV1(FragmentActivity fragmentActivity) {
            return ISingleCreationService.DefaultImpls.getViewModelProviderCompatV1(this, fragmentActivity);
        }

        @Override // com.ss.android.ugc.aweme.services.external.ISingleCreationService
        public ViewModelProvider getViewModelProviderCompat(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity);
            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
            return viewModelProviderOf;
        }
    };

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public void asyncService(Context context, String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public void asyncService(String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public void asyncServiceForMainRecordService(Context context, String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public void asyncServiceWithActivity(Context context, String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public void asyncServiceWithOutPanel(String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public String getEffectSDKVersion() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public void initDownloadableModelSupport() {
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public void setStartLivePageSize2Camera(int i) {
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IABTestService abTestService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAbilityService abilityService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public InterfaceC497690JWy accountService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAICreationQueueService aiCreationQueueService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAICreationService aiCreationService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0JX3 aigcDraftService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAIGCLoraService aigcLoraService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0GNS aigcPerfMonitorService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0JX2 aigcStickerService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0JX0 albumService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAudioModelService audioModelService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAVInnerPushService avInnerPushService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAvExternalJsBridgeService bridgeService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ICameraLayoutService cameraLayoutService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ICaoService caoService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IChallengeService challengeService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IActivityNameService classnameService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ICloneXService cloneXService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ICloseFriendsExternalService closeFriendsExternalService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ICloudAlbumService cloudAlbumService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ICommentInfiniService commentInfiniService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ICommentService commentService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public InterfaceC497700JWz commerceService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IComposerSchemaService composerSchemaService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IComposerService composerService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IConfigService configService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0G9Z creativeCollectService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IDownloadVideoService downloadVideoService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAVDraftService draftService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IDuetAndDuetSingService duetAndDuetSingService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0JX4 dynamicRecordService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IECommerceIMService ecommerceIMService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IEffectCacheManager effectCacheManager() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IEffectSdkService effectSdkService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAVExternalFamiliarService externalFamiliarService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IFeedbackService feedbackService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAVFilterService filterService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IGeneralPostService generalPostService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IGenericTemplateService genericTemplateService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IEffectFetchService getEffectFetchService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IGrootService grootService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IIMService imService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IImageService imageService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IInfoService infoService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IInitTaskService initService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IInteractFloatWindowService interactFloatWindowService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ILandingRecordService landingRecordService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ILargeTransactionService largeTransactionService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ILegacyService legacyService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ILocalLifeService localLifeService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAVLocalMediaService localMediaService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ILocalTestService localTestService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IMainEntranceService mainEntranceService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IMemoriesService memoriesService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IExternalMiniAppService miniAppService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAVModelService modelService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IMomentsService momentsService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAVMonitorService monitorService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IMultiMediaSDKService multiMediaSDKService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0JX7 networkService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IOpenPhotoNextService openGotoNextService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IOpenPlatformRecordEventService openPlatformRecordEventService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0JX6 performanceMonitorService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IPitayaFlashMobRedPacketService pitayaRedPacketService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IPixelPlasticService pixelPlasticService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IPublishPrivacyPermissionBizService publishPrivacyPermissionService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAVPublishService publishService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IPublishVideoToolsService publishVideoToolsService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IQrCodeService qrCodeService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0JX1 recommendFrameService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IRecordPageFragmentService recordPageFragmentService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IRecordWatchService recordWatchService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IRedPacketVideoService redPacketVideoService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IScanExtService scanService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IShareCommodityService shareCommodityService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IShareStoryService shareStoryService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ISicilyCacheManager sicilyCacheManager() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ISingleCreationService singleCreationService() {
        return this.defaultSCService;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ISmartVideoAnchorService smartVideoAnchorService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ISocialBrandService socialBrandService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ISocialExpressService socialExpressService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ISpecialPlusService specialPlusService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ISpecialPlusServiceV2 specialPlusServiceV2() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IStickPointVideoService stickPointService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IStickerViewService stickerViewService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IStoryMaskCameraService storyMaskCameraService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IStoryService storyService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ISuperEntranceService superEntranceService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ISyntheticService syntheticService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAVTypeFaceService typeFaceService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IVEPluginService vePluginService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IVegaCacheManager vegaCacheManager() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IVideoComposerService videoComposerService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public C0JX5 videoFeaturesService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IAvWaterMarkService waterMarkService() {
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IBenchmarkInitService benchmarkInitService() {
        return new IBenchmarkInitService() { // from class: com.ss.android.ugc.aweme.services.ExternalServiceDefault.benchmarkInitService.1
            @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkInitService
            public LegoRequest getBenchmarkInitComponent() {
                return new LegoRequest() { // from class: com.ss.android.ugc.aweme.services.ExternalServiceDefault$benchmarkInitService$1$getBenchmarkInitComponent$1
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
                    public void request(Context context, boolean z) {
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
                    public void run(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                    public int targetProcess() {
                        return 233832311;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                    public final /* synthetic */ TriggerType triggerType() {
                        return TriggerType.TASK_BOOT_FINISH;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                    public String key() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
                    public RequestType type() {
                        return RequestType.NORMAL;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IBenchmarkService benchmarkService() {
        return new IBenchmarkService() { // from class: com.ss.android.ugc.aweme.services.ExternalServiceDefault.benchmarkService.1
            @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService
            public float getByteBenchDeviceScore() {
                return -1.0f;
            }

            @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService
            public float getByteBenchVideoRecordScore() {
                return -1.0f;
            }

            @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService
            public void startBenchmark(int i) {
            }

            @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService
            public void stopBenchmark() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public ICutVideoService getCutVideoService() {
        return new CutVideoServiceDefault();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IExternalImageTemplateService imageTemplateService(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.allServices;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public IVESdkServiceForMiniApp veSdkServiceForMiniApp(String workSpace) {
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        return this.allServices;
    }
}
