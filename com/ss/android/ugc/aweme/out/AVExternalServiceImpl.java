package com.ss.android.ugc.aweme.out;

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
import X.C0JXM;
import X.C0JYD;
import X.C0L4P;
import X.C0RN8;
import X.C0RYI;
import X.C0T35;
import X.C0T36;
import X.C0T3F;
import X.C1098070eZW;
import X.C1369220lcr;
import X.C1371380lgL;
import X.C1766590vxm;
import X.C1898420zOP;
import X.C21388318gI;
import X.C2313061FZd;
import X.C2313171FZo;
import X.C2317371Fga;
import X.C385001Uv;
import X.C501790JfK;
import X.C505780Jll;
import X.C518010KDc;
import X.C758150Thq;
import X.C765340TtR;
import X.C765350TtS;
import X.C765530Ttk;
import X.InterfaceC497690JWy;
import X.InterfaceC497700JWz;
import Y.ACallableS130S0200000_37;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.view.TextureView;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.bef.effectsdk.BuildConfig;
import com.bef.effectsdk.view.BEFView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.tecommonenvinitializer.MultiMediaEnv;
import com.ss.android.tecommonenvinitializer.MultiMediaEnvContext;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.IAICreationService;
import com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.benchmark.BenchmarkInitService;
import com.ss.android.ugc.aweme.benchmark.BenchmarkServiceImpl;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl;
import com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.experiment.CleanEffectTaskFixAB;
import com.ss.android.ugc.aweme.experiment.CleanToolsStorageConfigN;
import com.ss.android.ugc.aweme.experiment.PresetStorageCleanAB;
import com.ss.android.ugc.aweme.external.AVDraftServiceImpl;
import com.ss.android.ugc.aweme.external.ActivityNameServiceImpl;
import com.ss.android.ugc.aweme.external.ChallengeServiceImpl;
import com.ss.android.ugc.aweme.external.CommentServiceImpl;
import com.ss.android.ugc.aweme.external.ConfigServiceImpl;
import com.ss.android.ugc.aweme.external.DownloadVideoServiceImpl;
import com.ss.android.ugc.aweme.external.ECommerceIMServiceImpl;
import com.ss.android.ugc.aweme.external.GrootServiceImpl;
import com.ss.android.ugc.aweme.external.InfoServiceImpl;
import com.ss.android.ugc.aweme.external.PitayaFlashMobRedPacketServiceImpl;
import com.ss.android.ugc.aweme.external.ability.AbilityServiceImpl;
import com.ss.android.ugc.aweme.external.ability.OpenPhotoNextServiceImpl;
import com.ss.android.ugc.aweme.external.ecom.ShareCommodityServiceImpl;
import com.ss.android.ugc.aweme.external.legacy.AVLegacyServiceImpl;
import com.ss.android.ugc.aweme.external.model.AvModelServiceImpl;
import com.ss.android.ugc.aweme.external.ui.AVMonitorServiceImpl;
import com.ss.android.ugc.aweme.external.ui.InitTaskServiceImpl;
import com.ss.android.ugc.aweme.external.ui.RedPacketVideoServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.features.VideoFeaturesServiceImpl;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.innerpush.AVInnerPushServiceImpl;
import com.ss.android.ugc.aweme.legoimpl.task.CleanEffectsTask;
import com.ss.android.ugc.aweme.legoimpl.task.CleanPresetTask;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesServiceImpl;
import com.ss.android.ugc.aweme.miniapp.ExternalMiniAppServiceImpl;
import com.ss.android.ugc.aweme.moments.service.MomentsServiceImpl;
import com.ss.android.ugc.aweme.plugin.VEPluginService;
import com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl;
import com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService;
import com.ss.android.ugc.aweme.serviceimpl.AudioModelServiceFactory;
import com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl;
import com.ss.android.ugc.aweme.services.AVPublishServiceImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.CameraLayoutServiceImpl;
import com.ss.android.ugc.aweme.services.DuetAndDuetSingServiceImpl;
import com.ss.android.ugc.aweme.services.IAVFilterService;
import com.ss.android.ugc.aweme.services.IAVInitializer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IRecordWatchService;
import com.ss.android.ugc.aweme.services.ISmartVideoAnchorService;
import com.ss.android.ugc.aweme.services.ImageServiceImpl;
import com.ss.android.ugc.aweme.services.RecordPageFragmentService;
import com.ss.android.ugc.aweme.services.ScanExtServiceImpl;
import com.ss.android.ugc.aweme.services.SyntheticServiceImpl;
import com.ss.android.ugc.aweme.services.audio.IAudioModeAVEnvOpt;
import com.ss.android.ugc.aweme.services.audio.IAudioModelService;
import com.ss.android.ugc.aweme.services.clonex.ChosenUser;
import com.ss.android.ugc.aweme.services.clonex.FontEndInfo;
import com.ss.android.ugc.aweme.services.clonex.ICloneXService;
import com.ss.android.ugc.aweme.services.clonex.IFriendsFetcher;
import com.ss.android.ugc.aweme.services.clonex.IGeckoLoader;
import com.ss.android.ugc.aweme.services.clonex.IMusicFetcher;
import com.ss.android.ugc.aweme.services.clonex.IProfile;
import com.ss.android.ugc.aweme.services.clonex.IShare;
import com.ss.android.ugc.aweme.services.clonex.LogLevel;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.ResultData;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.comment.ICommentInfiniService;
import com.ss.android.ugc.aweme.services.composer.IComposerSchemaService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.cutvideo.CutVideoService;
import com.ss.android.ugc.aweme.services.cutvideo.ICutVideoService;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.services.effect.BefViewParams;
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
import com.ss.android.ugc.aweme.services.external.IVideoEditorListener;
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
import com.ss.android.ugc.aweme.servicimpl.ABTestServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.CaoService;
import com.ss.android.ugc.aweme.servicimpl.EffectFetchServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.GenericTemplateServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.SmartVideoAnchorServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.closefriends.CloseFriendsExternalServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.inspire.EffectTemplateCollectServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.record.StoryMaskCameraServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.share_story.ShareStoryServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.PublishVideoToolsServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.config.RecordLegoExecutionStrategy;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl;
import com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusServiceImpl;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusServiceImplV2;
import com.ss.android.ugc.aweme.sticker.IStickerViewService;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService;
import com.ss.android.ugc.aweme.tools.live.sticker.StickerViewServiceImpl;
import com.ss.android.ugc.dynamic.api.DynamicRecordServiceImpl;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.bduploader.BDObjectInfo;
import com.ss.bduploader.BDObjectUploader;
import com.ss.bduploader.BDObjectUploaderListener;
import com.ss.bduploader.BDUploadUtil;
import dmt.av.video.loader.TELibraryLoaderManager;
import dmt.av.video.superentrance.SuperEntranceServiceImpl;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes47.dex */
public final class AVExternalServiceImpl implements IExternalService {
    public static volatile AVExternalServiceImpl LJJIZ;
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final ComposerServiceImpl LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public final Lazy LJJIJIL;
    public final Lazy LJJIJL;
    public final Lazy LJJIJLIJ;
    public final String LJJIL;

    public static AVExternalServiceImpl LIZIZ() {
        if (LJJIZ == null) {
            synchronized (AVExternalServiceImpl.class) {
                if (LJJIZ == null) {
                    LJJIZ = new AVExternalServiceImpl();
                }
            }
        }
        return LJJIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAICreationQueueService aiCreationQueueService() {
        return AICreationQueueServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAICreationService aiCreationService() {
        return AICreationServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0JX3 aigcDraftService() {
        return AIGCDraftServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0GNS aigcPerfMonitorService() {
        return AIGCPerfMonitor.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0JX2 aigcStickerService() {
        return AIGCStickerServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IComposerSchemaService composerSchemaService() {
        return ComposerSchemaServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IComposerService composerService() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IDownloadVideoService downloadVideoService() {
        return DownloadVideoServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IEffectCacheManager effectCacheManager() {
        return C0JXM.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IEffectSdkService effectSdkService() {
        return new IEffectSdkService() { // from class: X.0xY4
            @Override // com.ss.android.ugc.aweme.services.effect.IEffectSdkService
            public final String getEffectSDKVersion() {
                Application application = C2317371Fga.LIZ;
                return BuildConfig.VERSION_NAME;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [T, android.view.View, com.bef.effectsdk.view.BEFView] */
            @Override // com.ss.android.ugc.aweme.services.effect.IEffectSdkService
            public final View createBefView(final BefViewParams befViewParams) {
                Intrinsics.checkNotNullParameter(befViewParams, "befViewParams");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                BEFView.Builder builderObtain = BEFView.Builder.obtain();
                builderObtain.setRenderSize(UIUtils.getScreenWidth(befViewParams.getContext()), UIUtils.getScreenHeight(befViewParams.getContext()));
                builderObtain.setFPS(befViewParams.getFps());
                builderObtain.setSceneKey(BEFView.BEFViewSceneKey.GAME);
                builderObtain.setFitMode(BEFView.FitMode.FILL_SCREEN);
                ?? Build = builderObtain.build(befViewParams.getContext());
                objectRef.element = Build;
                if (Build != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Build, befViewParams.getLayoutParams());
                }
                TextureView textureView = (TextureView) objectRef.element;
                if (textureView != null) {
                    textureView.setOpaque(befViewParams.isOpaque());
                }
                BEFView bEFView = (BEFView) objectRef.element;
                if (bEFView != null) {
                    bEFView.setStickerPath(befViewParams.getStickerPath());
                }
                BEFView bEFView2 = (BEFView) objectRef.element;
                if (bEFView2 != null) {
                    bEFView2.addMessageListener(new BEFView.MessageListener() { // from class: X.0xY5
                        @Override // com.bef.effectsdk.view.BEFView.MessageListener
                        public final void onMessageReceived(long j, long j2, long j3, String str) {
                            befViewParams.getMessageListener().onMessageReceived(j, j2, j3, str);
                        }
                    });
                }
                befViewParams.getLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0R3q
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_RESUME) {
                            onResume();
                        } else if (event == Lifecycle.Event.ON_PAUSE) {
                            onPause();
                        } else if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                    public final void onPause() {
                        BEFView bEFView3 = objectRef.element;
                        if (bEFView3 != null) {
                            bEFView3.onPause();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResume() {
                        BEFView bEFView3 = objectRef.element;
                        if (bEFView3 != null) {
                            bEFView3.onResume();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        BEFView bEFView3 = objectRef.element;
                        if (bEFView3 != null) {
                            bEFView3.onDestroy();
                        }
                        objectRef.element = null;
                    }
                });
                return (View) objectRef.element;
            }

            @Override // com.ss.android.ugc.aweme.services.effect.IEffectSdkService
            public final void postBefViewMsg(View view, long j, long j2, long j3, String arg3) {
                BEFView bEFView;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(arg3, "arg3");
                if ((view instanceof BEFView) && (bEFView = (BEFView) view) != null) {
                    bEFView.postMessage(j, j2, j3, arg3);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IIMService imService() {
        return C1098070eZW.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ILandingRecordService landingRecordService() {
        return new ILandingRecordService() { // from class: X.0RR4
            @Override // com.ss.android.ugc.aweme.services.recording.ILandingRecordService
            public final boolean needLegoExecutionDegrade() {
                return RecordLegoExecutionStrategy.LIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IMainEntranceService mainEntranceService() {
        return new IMainEntranceService() { // from class: X.1Cxq
            @Override // com.ss.android.ugc.aweme.services.external.IMainEntranceService
            public final void cleanEffectImmediatelyOnlyForTest(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.services.external.IMainEntranceService
            public final void cleanPresetImmediatelyOnlyForTest(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.services.external.IMainEntranceService
            public final void startCleanEffect(Context context) {
                MainTabPreferences mainTabPreferences;
                Intrinsics.checkNotNullParameter(context, "context");
                if (!CleanEffectsTask.a) {
                    CleanEffectsTask.a = true;
                    if (!AppMonitor.INSTANCE.isAppBackground()) {
                        if (((Boolean) CleanEffectTaskFixAB.LIZ.getValue()).booleanValue()) {
                            CleanEffectsTask.a = false;
                        }
                    } else {
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Iterator it = C0T3F.LIZIZ.keySet().iterator();
                            while (it.hasNext()) {
                                C1371380lgL c1371380lgL = (C1371380lgL) C0T3F.LIZ.get((String) it.next());
                                if (c1371380lgL != null) {
                                    CleanEffectsTask.c.storeLong(c1371380lgL.LJIILIIL.getUnzipPath(), jCurrentTimeMillis);
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg2.ta.cle2", "ufonusesta5andcle1", "java/lang/Throwable", ProfileManager.VERSION);
                            C1G59.LJIIIIZZ(C530450KkS.LIZIZ, "updateFontUseStatAndClean", th);
                        }
                        MainTabPreferences mainTabPreferences2 = (MainTabPreferences) HomeSpManager.getSP(context.getApplicationContext(), MainTabPreferences.class);
                        if (mainTabPreferences2 != null && System.currentTimeMillis() - mainTabPreferences2.getCleanEffectsLastTime(0L) > ((Number) CleanToolsStorageConfigN.LIZ.getValue()).intValue() * 24 * 60 * 60 * 1000) {
                            Context applicationContext = context.getApplicationContext();
                            try {
                                CleanEffectsTask.LIZ(applicationContext);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg2.ta.cle2", "delexp1ef", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            ((MainTabPreferences) HomeSpManager.getSP(applicationContext, MainTabPreferences.class)).setCleanEffectsLastTime(System.currentTimeMillis());
                        }
                    }
                }
                if (!CleanPresetTask.b && AppMonitor.INSTANCE.isAppBackground()) {
                    CleanPresetTask.b = true;
                    Context applicationContext2 = context.getApplicationContext();
                    if (((Boolean) PresetStorageCleanAB.LIZ.getValue()).booleanValue() && (mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(applicationContext2, MainTabPreferences.class)) != null) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        long cleanPresetLastTime = mainTabPreferences.getCleanPresetLastTime(0L);
                        SimpleDateFormat simpleDateFormat = CleanPresetTask.a;
                        simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis2));
                        simpleDateFormat.format(Long.valueOf(cleanPresetLastTime));
                        if (jCurrentTimeMillis2 - cleanPresetLastTime > 1 * 24 * 60 * 60 * 1000) {
                            Context applicationContext3 = context.getApplicationContext();
                            try {
                                CleanPresetTask.LIZ(applicationContext3);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg2.ta.cle13", "delexp1fi", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            ((MainTabPreferences) HomeSpManager.getSP(applicationContext3, MainTabPreferences.class)).setCleanPresetLastTime(System.currentTimeMillis());
                        }
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IMultiMediaSDKService multiMediaSDKService() {
        return new IMultiMediaSDKService() { // from class: X.0vxZ
            @Override // com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService
            public final HashMap<String, String> getBuildConfig() throws SecurityException {
                HashMap<String, String> map = new HashMap<>();
                Field[] fields = C1766470vxa.class.getFields();
                Intrinsics.checkNotNullExpressionValue(fields, "getFields(...)");
                for (Field field : fields) {
                    map.put(field.getName(), String.valueOf(field.get(null)));
                }
                map.put("EFFECT_SDK_VERSION", BuildConfig.FULL_VERSION);
                map.put("NLEMEDIA_PUBLIC_VERSION", "19.6.0.284");
                return map;
            }

            @Override // com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService
            public final String getValue(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (Intrinsics.areEqual(key, "enable_vehook")) {
                    C1766490vxc c1766490vxc = MultiMediaEnv.LIZ;
                    return String.valueOf(C1766490vxc.LIZIZ().LIZIZ);
                }
                if (Intrinsics.areEqual(key, "enable_push_so")) {
                    C1766490vxc c1766490vxc2 = MultiMediaEnv.LIZ;
                    return String.valueOf(C1766490vxc.LIZIZ().LIZ);
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService
            public final void setValues(HashMap<String, String> kv) {
                Intrinsics.checkNotNullParameter(kv, "kv");
                for (Map.Entry<String, String> entry : kv.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (Intrinsics.areEqual(key, "enable_vehook")) {
                        C1766490vxc c1766490vxc = MultiMediaEnv.LIZ;
                        C1766490vxc.LIZIZ().LIZIZ = Boolean.parseBoolean(value);
                    } else if (Intrinsics.areEqual(key, "enable_push_so")) {
                        C1766490vxc c1766490vxc2 = MultiMediaEnv.LIZ;
                        C1766490vxc.LIZIZ().LIZ = Boolean.parseBoolean(value);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService
            public final void configEnv(HashMap<String, String> env) {
                MultiMediaEnvContext.HostBuildType hostBuildType;
                MultiMediaEnvContext.BundleType bundleType;
                Intrinsics.checkNotNullParameter(env, "env");
                C1766490vxc c1766490vxc = MultiMediaEnv.LIZ;
                MultiMediaEnvContext multiMediaEnvContext = new MultiMediaEnvContext();
                String str = env.get("bundle_type");
                if (str != null) {
                    if (Intrinsics.areEqual(str, "plugin")) {
                        bundleType = MultiMediaEnvContext.BundleType.PLUGIN;
                    } else {
                        bundleType = MultiMediaEnvContext.BundleType.INTEGRATION;
                    }
                    Intrinsics.checkNotNullParameter(bundleType, "<set-?>");
                    multiMediaEnvContext.LIZIZ = bundleType;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set env: ");
                    sb.append(str);
                    StringBuilderCache.release(sb);
                }
                String str2 = env.get("host_build_type");
                if (str2 != null) {
                    if (Intrinsics.areEqual(str2, "internal")) {
                        hostBuildType = MultiMediaEnvContext.HostBuildType.INTERNAL;
                    } else {
                        hostBuildType = MultiMediaEnvContext.HostBuildType.OFFICIAL;
                    }
                    Intrinsics.checkNotNullParameter(hostBuildType, "<set-?>");
                    multiMediaEnvContext.LIZ = hostBuildType;
                }
                synchronized (c1766490vxc) {
                    if (MultiMediaEnv.LIZJ != 1) {
                        MultiMediaEnvContext.HostBuildType hostBuildType2 = multiMediaEnvContext.LIZ;
                        Intrinsics.checkNotNullParameter(hostBuildType2, "<set-?>");
                        multiMediaEnvContext.LIZ = hostBuildType2;
                        Intrinsics.checkNotNullParameter(multiMediaEnvContext.LIZIZ, "<set-?>");
                        WeakReference<Context> weakReference = new WeakReference<>(null);
                        MultiMediaEnv.LJ = weakReference;
                        if (weakReference.get() == null) {
                            MultiMediaEnv.LJ = new WeakReference<>(C1766490vxc.LIZ());
                        }
                        MultiMediaEnv.LIZJ = 1;
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IPixelPlasticService pixelPlasticService() {
        return PixelPlasticServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IShareCommodityService shareCommodityService() {
        return ShareCommodityServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ISicilyCacheManager sicilyCacheManager() {
        return C505780Jll.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IVegaCacheManager vegaCacheManager() {
        return C0JYD.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0JX0 albumService() {
        return new CreativeAlbumServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAVInnerPushService avInnerPushService() {
        return new AVInnerPushServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IBenchmarkInitService benchmarkInitService() {
        return new BenchmarkInitService();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IBenchmarkService benchmarkService() {
        return new BenchmarkServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ICameraLayoutService cameraLayoutService() {
        return new CameraLayoutServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ICloneXService cloneXService() {
        return new ICloneXService() { // from class: X.1Abf
            public final /* synthetic */ ProfileNaviService LIZ = ProfileNaviService.LIZ;

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void clearUserConfigCache(Context context, String uid) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uid, "uid");
                this.LIZ.clearUserConfigCache(context, uid);
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void destroyCloneX() {
                this.LIZ.destroyCloneX();
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final EffectManager getEffectManager(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return this.LIZ.getEffectManager(context);
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void notifyAndClear(ResultData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.notifyAndClear(data);
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setExperiment(int i, Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.LIZ.setExperiment(i, value);
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void showChangeRoleBottomSheet(FragmentActivity activity, FontEndInfo frontEndInfo, Function1<? super ArrayList<ChosenUser>, Unit> callBack) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(frontEndInfo, "frontEndInfo");
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                this.LIZ.showChangeRoleBottomSheet(activity, frontEndInfo, callBack);
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void start(Context context, ProfileNaviParam param, Function1<? super ResultData, Unit> function1) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(param, "param");
                this.LIZ.start(context, param, function1);
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void startService(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ.startService(context);
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setEditVideoListener(Function1<? super NaviPublishMediaInfo, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ.getClass();
                ProfileNaviService.LJ = callback;
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setFriendsFetcher(IFriendsFetcher fetcher) {
                Intrinsics.checkNotNullParameter(fetcher, "fetcher");
                this.LIZ.getClass();
                ProfileNaviService.LJIIJJI = fetcher;
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setGeckoLoader(IGeckoLoader api) {
                Intrinsics.checkNotNullParameter(api, "api");
                this.LIZ.getClass();
                ProfileNaviService.LJIIL = api;
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setLightInteractionMsgListener(Function2<? super String, ? super String, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ.getClass();
                ProfileNaviService.LIZLLL = callback;
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setLogger(Function2<? super LogLevel, ? super String, Unit> logger) {
                Intrinsics.checkNotNullParameter(logger, "logger");
                this.LIZ.getClass();
                ProfileNaviService.LJIIIZ = logger;
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setMusicFetcher(IMusicFetcher fetcher) {
                Intrinsics.checkNotNullParameter(fetcher, "fetcher");
                this.LIZ.getClass();
                ProfileNaviService.LJIIIIZZ = fetcher;
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setPrivateChatPageListener(Function1<? super String, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ.getClass();
                ProfileNaviService.LIZJ = callback;
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setProfileApi(IProfile api) {
                Intrinsics.checkNotNullParameter(api, "api");
                this.LIZ.getClass();
                ProfileNaviService.LJII = api;
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setPublishListener(Function1<? super NaviPublishMediaInfo, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ.getClass();
                ProfileNaviService.LJFF = callback;
            }

            @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
            public final void setShareApi(IShare api) {
                Intrinsics.checkNotNullParameter(api, "api");
                this.LIZ.getClass();
                ProfileNaviService.LJI = api;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final InterfaceC497700JWz commerceService() {
        InterfaceC497700JWz COMMERCE_SERVICE = C2317371Fga.LJIIJJI;
        Intrinsics.checkNotNullExpressionValue(COMMERCE_SERVICE, "COMMERCE_SERVICE");
        return COMMERCE_SERVICE;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0G9Z creativeCollectService() {
        return new EffectTemplateCollectServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IDuetAndDuetSingService duetAndDuetSingService() {
        return DuetAndDuetSingServiceImpl.Companion.getINSTANCE();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0JX4 dynamicRecordService() {
        return new DynamicRecordServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IECommerceIMService ecommerceIMService() {
        return new ECommerceIMServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAVExternalFamiliarService externalFamiliarService() {
        return new IAVExternalFamiliarService() { // from class: X.0Qot
            @Override // com.ss.android.ugc.aweme.services.familiar.IAVExternalFamiliarService
            public final boolean disableLivePodcastApi() {
                return C2317371Fga.LJIIZILJ.disableLivePodcastApi();
            }

            @Override // com.ss.android.ugc.aweme.services.familiar.IAVExternalFamiliarService
            public final Task<Boolean> isLiveEnable() {
                C2317371Fga.LJIIZILJ.LIZIZ();
                Task<Boolean> taskLJIILIIL = C2317371Fga.LJIIZILJ.LJIILIIL();
                Intrinsics.checkNotNull(taskLJIILIIL);
                return taskLJIILIIL;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IFeedbackService feedbackService() {
        return new IFeedbackService() { // from class: X.18p0
            @Override // com.ss.android.ugc.aweme.services.external.IFeedbackService
            public final Task<String> createFeedbackUploadALogTask(String mockConfigFileNameToken) {
                Intrinsics.checkNotNullParameter(mockConfigFileNameToken, "mockConfigFileNameToken");
                String sdkV4AuthKey = C2268221DjV.LIZ().LJIJJLI().getSdkV4AuthKey("");
                if (sdkV4AuthKey.length() == 0) {
                    UploaderService.LIZ(true);
                    return null;
                }
                UploadVideoConfig videoUploadConfig = ((UploadAuthKeyConfig) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), sdkV4AuthKey, UploadAuthKeyConfig.class)).a;
                Intrinsics.checkNotNull(videoUploadConfig);
                final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                Intrinsics.checkNotNullParameter(videoUploadConfig, "videoUploadConfig");
                int i = C1396410mKi.LIZ;
                final BDObjectUploader bDObjectUploader = new BDObjectUploader();
                BDUploadUtil.setEnableNativeLog(Boolean.FALSE);
                bDObjectUploader.setMaxFailTime(videoUploadConfig.l);
                bDObjectUploader.setSliceSize(videoUploadConfig.j);
                bDObjectUploader.setFileRetryCount(videoUploadConfig.k);
                bDObjectUploader.setUploadDomain(videoUploadConfig.d);
                bDObjectUploader.setRWTimeout(videoUploadConfig.h);
                bDObjectUploader.setSliceRetryCount(videoUploadConfig.i);
                bDObjectUploader.setTopAccessKey(videoUploadConfig.c.getAccessKeyId());
                bDObjectUploader.setTopSecretKey(videoUploadConfig.c.getSecretAccessKey());
                bDObjectUploader.setTopSessionToken(videoUploadConfig.c.getSessionToken());
                bDObjectUploader.setSpaceName(videoUploadConfig.c.getSpaceName());
                bDObjectUploader.setSocketNum(videoUploadConfig.z);
                bDObjectUploader.setEnableHttps(videoUploadConfig.g);
                String absolutePath = new BdFile(mockConfigFileNameToken).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                bDObjectUploader.setListener(new BDObjectUploaderListener() { // from class: X.0jia
                    @Override // com.ss.bduploader.BDObjectUploaderListener
                    public final int objectUploadCheckNetState(int i2, int i3) {
                        return 0;
                    }

                    @Override // com.ss.bduploader.BDObjectUploaderListener
                    public final void onLog(int i2, int i3, String info) {
                        Intrinsics.checkNotNullParameter(info, "info");
                    }

                    @Override // com.ss.bduploader.BDObjectUploaderListener
                    public final void onNotify(int i2, long j, BDObjectInfo info) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        if (i2 != 6) {
                            if (i2 == 7) {
                                taskCompletionSource.LIZJ("failed");
                                bDObjectUploader.close();
                                return;
                            }
                            return;
                        }
                        taskCompletionSource.LIZJ(info.mImageTosKey);
                        bDObjectUploader.close();
                    }
                });
                bDObjectUploader.setFilePath(1, new String[]{absolutePath});
                bDObjectUploader.start();
                return taskCompletionSource.getTask();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IGenericTemplateService genericTemplateService() {
        return new GenericTemplateServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IImageService imageService() {
        return ImageServiceImpl.Companion.getINSTANCE();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final void initDownloadableModelSupport() {
        C2317371Fga.LIZLLL(true);
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IInitTaskService initService() {
        return new InitTaskServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IInteractFloatWindowService interactFloatWindowService() {
        return new IInteractFloatWindowService() { // from class: X.1FZn
            @Override // com.ss.android.ugc.aweme.services.external.IInteractFloatWindowService
            public final boolean isLinkMicFloatWindowShowing() {
                return C2317371Fga.LJJIJLIJ;
            }

            @Override // com.ss.android.ugc.aweme.services.external.IInteractFloatWindowService
            public final void setLinkMicFloatWindowState(boolean z) {
                C2317371Fga.LJJIJLIJ = z;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ILegacyService legacyService() {
        AVLegacyServiceImpl aVLegacyServiceImpl = AVLegacyServiceImpl.LJFF;
        return AVLegacyServiceImpl.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IExternalMiniAppService miniAppService() {
        return new ExternalMiniAppServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0JX7 networkService() {
        return new C0JX7() { // from class: X.0Kza
            @Override // X.C0JX7
            public final <T> T creativeNetworkApi(String baseUrl, Class<T> api, int i, boolean z, List<? extends Interceptor> list, Object obj) {
                Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                Intrinsics.checkNotNullParameter(api, "api");
                C0GH8 c0gh8 = new C0GH8(0);
                c0gh8.LIZ = z;
                c0gh8.LIZIZ = list;
                c0gh8.LIZJ = obj;
                return (T) CreativeNetworkFactory.LIZ(baseUrl, api, i, c0gh8);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IPitayaFlashMobRedPacketService pitayaRedPacketService() {
        Lazy<PitayaFlashMobRedPacketServiceImpl> lazy = PitayaFlashMobRedPacketServiceImpl.LIZLLL;
        return C518010KDc.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IPublishVideoToolsService publishVideoToolsService() {
        return new PublishVideoToolsServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IRecordPageFragmentService recordPageFragmentService() {
        return new RecordPageFragmentService();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IRecordWatchService recordWatchService() {
        return new IRecordWatchService() { // from class: X.0QlU
            @Override // com.ss.android.ugc.aweme.services.IRecordWatchService
            public final void onPreloadClass() {
                C683960QlT.LIZ = true;
            }

            @Override // com.ss.android.ugc.aweme.services.IRecordWatchService
            public final void startRecord() {
                C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "click to open camera");
                C683960QlT.LIZIZ = System.currentTimeMillis();
                C683960QlT.LIZLLL = -1L;
                C683960QlT.LIZJ = C683960QlT.LIZ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ISocialBrandService socialBrandService() {
        return new ISocialBrandService() { // from class: X.0m9e
            @Override // com.ss.android.ugc.aweme.services.social.ISocialBrandService
            public final String replaceBrand(String str, Map<String, String> map) {
                return BrandService.INSTANCE.getString(str, map);
            }

            @Override // com.ss.android.ugc.aweme.services.social.ISocialBrandService
            public final String replaceBrand(int i, Map<String, String> map) {
                return BrandService.INSTANCE.getString(i, map);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IStickPointVideoService stickPointService() {
        return new IStickPointVideoService() { // from class: X.0zRw
            @Override // com.ss.android.ugc.aweme.services.external.IStickPointVideoService
            public final void synthesisVideo(List<String> paths, final IStickPointVideoService.SynthesisVideoCallback callback, final C567980M9h c567980M9h) {
                Intrinsics.checkNotNullParameter(paths, "paths");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
                C2317371Fga.LJ();
                Intrinsics.checkNotNull(applicationContext);
                C1900640zRz c1900640zRz = new C1900640zRz();
                String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("shopping");
                String absolutePath = new File(strLJ, "resize").getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                C1900620zRx c1900620zRx = c1900640zRz.LIZ;
                c1900620zRx.getClass();
                c1900620zRx.LJ = absolutePath;
                String absolutePath2 = new File(strLJ, "synthesis").getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                C1900620zRx c1900620zRx2 = c1900640zRz.LIZ;
                if (StringsKt__StringsKt.endsWith$default((CharSequence) absolutePath2, '/', false, 2, (Object) null)) {
                    absolutePath2 = absolutePath2.substring(0, absolutePath2.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "substring(...)");
                }
                c1900620zRx2.getClass();
                c1900620zRx2.LIZLLL = absolutePath2;
                C1900620zRx c1900620zRx3 = c1900640zRz.LIZ;
                c1900620zRx3.LIZ = OpenOptimizeTakePhotoMaxW.OPTION_W;
                c1900620zRx3.LIZIZ = OpenOptimizeTakePhotoMaxH.OPTION_H;
                final C1900580zRt c1900580zRt = new C1900580zRt(applicationContext, c1900620zRx3);
                if (c567980M9h != null) {
                    c567980M9h.LIZJ(new InterfaceC567990M9i() { // from class: X.0zRy
                        @Override // X.InterfaceC567990M9i
                        public final void onCancel() {
                            c1900580zRt.LJIIJ.LIZ();
                        }
                    });
                }
                c1900580zRt.LJ = new InterfaceC1900590zRu() { // from class: X.0zRv
                    @Override // X.InterfaceC1900590zRu
                    public final void onError(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C567980M9h c567980M9h2 = c567980M9h;
                        if (c567980M9h2 == null || !c567980M9h2.LIZIZ()) {
                            callback.onError(-1, msg);
                        }
                    }

                    @Override // X.InterfaceC1900590zRu
                    public final void LIZ(C1900540zRp result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        C567980M9h c567980M9h2 = c567980M9h;
                        if (c567980M9h2 == null || !c567980M9h2.LIZIZ()) {
                            List<VideoSegment> list = result.LIZJ;
                            C1900610zRw c1900610zRw = this;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (VideoSegment videoSegment : list) {
                                c1900610zRw.getClass();
                                String str = videoSegment.C;
                                Intrinsics.checkNotNullExpressionValue(str, "getOriginPath(...)");
                                arrayList.add(new VideoImageExtractBean(str, videoSegment.LJIIIIZZ(), videoSegment.LJ() - videoSegment.LJIIIIZZ()));
                            }
                            callback.onComplete(new IStickPointVideoService.SynthesisVideoResult(result.LIZ, result.LIZIZ, arrayList));
                        }
                    }
                };
                Task.callInBackground(new ACallableS130S0200000_37(c1900580zRt, paths, 2));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IStickerViewService stickerViewService() {
        return new StickerViewServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ISyntheticService syntheticService() {
        return new SyntheticServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAVTypeFaceService typeFaceService() {
        return new IAVTypeFaceService() { // from class: com.ss.android.ugc.aweme.out.AVExternalServiceImpl.typeFaceService.1
            @Override // com.ss.android.ugc.aweme.services.external.IAVTypeFaceService
            public final void prefetch(final Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady();
                final AVExternalServiceImpl aVExternalServiceImpl = AVExternalServiceImpl.this;
                iExternalService.asyncService("AVExternalServiceImpl", new IExternalService.ServiceLoadCallback() { // from class: X.0GhJ
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onDismiss() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onOK() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onFailed() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                        RuntimeException runtimeException = new RuntimeException("IAVTypeFaceService, decompress fail");
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(aVExternalServiceImpl.LJJIL);
                        sb.append(", ");
                        sb.append(runtimeException.getMessage());
                        sb.append(", ");
                        sb.append(Log.getStackTraceString(runtimeException));
                        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        C0T35.LIZIZ().LIZJ(context);
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.services.external.IAVTypeFaceService
            public final Typeface getTypefaceByFontName(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                C0T35.LIZIZ().getClass();
                Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = null;
                if (!TextUtils.isEmpty(name)) {
                    ThreadSafeLinkedHashMap threadSafeLinkedHashMap = C0T3F.LIZ;
                    if (threadSafeLinkedHashMap.size() != 0) {
                        Iterator it = threadSafeLinkedHashMap.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C1371380lgL c1371380lgL = (C1371380lgL) it.next();
                            if (name.equals(c1371380lgL.LIZ)) {
                                String str = c1371380lgL.LJ;
                                if (!TextUtils.isEmpty(str)) {
                                    Typeface typeface = (Typeface) C0T3F.LIZIZ.get(str);
                                    if (typeface == null) {
                                        ThreadSafeLinkedHashMap threadSafeLinkedHashMap2 = C0T3F.LIZ;
                                        if (threadSafeLinkedHashMap2.get(str) != null) {
                                            String str2 = ((C1371380lgL) threadSafeLinkedHashMap2.get(str)).LJIIJJI;
                                            if (!TextUtils.isEmpty(str2) && new File(str2).exists()) {
                                                try {
                                                    typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(str2);
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fon.tex11", "loty", "java/lang/Exception", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            }
                                            if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                                                C0T3F.LIZIZ.put(str, typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile);
                                                return typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
                                            }
                                        }
                                    }
                                    return typeface;
                                }
                            }
                        }
                    }
                }
                return typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
            }

            @Override // com.ss.android.ugc.aweme.services.external.IAVTypeFaceService
            public final Object downloadTypefaceByEffectId(Context context, String str, Continuation<? super Boolean> continuation) {
                DMTEditTextStickerMgr.LIZ();
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
                cancellableContinuationImpl.initCancellability();
                C0T36.LJIIIIZZ().LJIJJLI(context, CollectionsKt__CollectionsKt.arrayListOf(str), new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.out.AVExternalServiceImpl$typeFaceService$1$downloadTypefaceByEffectId$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        Boolean bool2 = bool;
                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(bool2);
                        cancellableContinuation.resumeWith(bool2);
                        return Unit.INSTANCE;
                    }
                });
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return result;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IVEPluginService vePluginService() {
        return new VEPluginService();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0JX5 videoFeaturesService() {
        return new VideoFeaturesServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IABTestService abTestService() {
        return (ABTestServiceImpl) this.LJIIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAbilityService abilityService() {
        return (AbilityServiceImpl) this.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final InterfaceC497690JWy accountService() {
        InterfaceC497690JWy accountService = AVServiceProxyImpl.createIFoundationAVServiceProxybyMonsterPlugin(false).getAccountService();
        Intrinsics.checkNotNullExpressionValue(accountService, "getAccountService(...)");
        return accountService;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAIGCLoraService aigcLoraService() {
        return (AIGCLoraServiceImpl) this.LJJIJL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAvExternalJsBridgeService bridgeService() {
        return (IAvExternalJsBridgeService) this.LJJIII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ICaoService caoService() {
        return (CaoService) this.LJIILJJIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IChallengeService challengeService() {
        return ChallengeServiceImpl.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IActivityNameService classnameService() {
        Lazy<ActivityNameServiceImpl> lazy = ActivityNameServiceImpl.LIZ;
        return ActivityNameServiceImpl.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ICloseFriendsExternalService closeFriendsExternalService() {
        return (CloseFriendsExternalServiceImpl) this.LJIILLIIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ICloudAlbumService cloudAlbumService() {
        return (CloudAlbumServiceImpl) this.LJJIIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ICommentInfiniService commentInfiniService() {
        return (C501790JfK) this.LJIJJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ICommentService commentService() {
        return CommentServiceImpl.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IConfigService configService() {
        return (ConfigServiceImpl) this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAVDraftService draftService() {
        return (AVDraftServiceImpl) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAVFilterService filterService() {
        return (C1369220lcr) this.LJJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IGeneralPostService generalPostService() {
        return (GeneralPostServiceImpl) this.LJJIJLIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ICutVideoService getCutVideoService() {
        return (CutVideoService) this.LJIIIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IEffectFetchService getEffectFetchService() {
        Lazy<EffectFetchServiceImpl> lazy = EffectFetchServiceImpl.LJFF;
        return EffectFetchServiceImpl.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IGrootService grootService() {
        Lazy<GrootServiceImpl> lazy = GrootServiceImpl.LIZ;
        return GrootServiceImpl.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IInfoService infoService() {
        return (InfoServiceImpl) this.LJII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ILargeTransactionService largeTransactionService() {
        return (C1898420zOP) this.LJJIIJZLJL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ILocalLifeService localLifeService() {
        return (LocalLifeServiceImpl) this.LJJIJIIJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAVLocalMediaService localMediaService() {
        return (C0RYI) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ILocalTestService localTestService() {
        return (C2313171FZo) this.LJIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IMemoriesService memoriesService() {
        return (MemoriesServiceImpl) this.LJJIIZI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAVModelService modelService() {
        return (AvModelServiceImpl) this.LJJIFFI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IMomentsService momentsService() {
        return MomentsServiceImpl.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAVMonitorService monitorService() {
        return (AVMonitorServiceImpl) this.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IOpenPhotoNextService openGotoNextService() {
        return (OpenPhotoNextServiceImpl) this.LJIIJJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IOpenPlatformRecordEventService openPlatformRecordEventService() {
        return (IOpenPlatformRecordEventService) this.LJJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0JX6 performanceMonitorService() {
        return (C21388318gI) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IPublishPrivacyPermissionBizService publishPrivacyPermissionService() {
        return (C758150Thq) this.LJIJJLI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAVPublishService publishService() {
        AVPublishServiceImpl aVPublishServiceImpl = AVPublishServiceImpl.getInstance();
        Intrinsics.checkNotNullExpressionValue(aVPublishServiceImpl, "getInstance(...)");
        return aVPublishServiceImpl;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IQrCodeService qrCodeService() {
        return (C0RN8) this.LJIILIIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final C0JX1 recommendFrameService() {
        return RecommendFrameUploadServiceImpl.LJIILJJIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IRedPacketVideoService redPacketVideoService() {
        Lazy<RedPacketVideoServiceImpl> lazy = RedPacketVideoServiceImpl.LIZ;
        return RedPacketVideoServiceImpl.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IScanExtService scanService() {
        return (ScanExtServiceImpl) this.LJJIJIIJIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IShareStoryService shareStoryService() {
        return (ShareStoryServiceImpl) this.LJIJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ISingleCreationService singleCreationService() {
        return (C765530Ttk) this.LJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ISmartVideoAnchorService smartVideoAnchorService() {
        return (SmartVideoAnchorServiceImpl) this.LJJIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ISocialExpressService socialExpressService() {
        return (C0L4P) this.LJIILL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ISpecialPlusService specialPlusService() {
        return SpecialPlusServiceImpl.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ISpecialPlusServiceV2 specialPlusServiceV2() {
        return (SpecialPlusServiceImplV2) this.LJJIJIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IStoryMaskCameraService storyMaskCameraService() {
        Lazy<StoryMaskCameraServiceImpl> lazy = StoryMaskCameraServiceImpl.LIZ;
        return StoryMaskCameraServiceImpl.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IStoryService storyService() {
        return (StoryServiceImpl) this.LJJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final ISuperEntranceService superEntranceService() {
        return SuperEntranceServiceImpl.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IVideoComposerService videoComposerService() {
        return (VideoComposerServiceImpl) this.LJIIZILJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAvWaterMarkService waterMarkService() {
        return (C2313061FZd) this.LJJII.getValue();
    }

    public static IExternalService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IExternalService.class, false);
        if (serviceFromMap != null) {
            return (IExternalService) serviceFromMap;
        }
        return LIZIZ();
    }

    public final void LIZJ() {
        IAVInitializer iAVInitializer = (IAVInitializer) this.LIZ.getValue();
        if (iAVInitializer != null) {
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            iAVInitializer.ensureInitialize(application);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IAudioModelService audioModelService() {
        Lazy<AudioModelServiceFactory> lazy = AudioModelServiceFactory.LIZIZ;
        AudioModelServiceFactory value = AudioModelServiceFactory.LIZIZ.getValue();
        value.LIZ = new IAudioModeAVEnvOpt() { // from class: X.1FJo
            @Override // com.ss.android.ugc.aweme.services.audio.IAudioModeAVEnvOpt
            public final void initDownloadableModel() {
                C2317371Fga.LIZLLL(true);
            }
        };
        return value;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final String getEffectSDKVersion() {
        try {
            String effectSDKVer = VESDK.getEffectSDKVer();
            Intrinsics.checkNotNullExpressionValue(effectSDKVer, "getEffectSDKVer(...)");
            return effectSDKVer;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.out7.ave", "gefsdkve", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public AVExternalServiceImpl() {
        if (!C385001Uv.LJ("ab_repo_cold_boot").LIZ("douyin_avservice_init_opt_AB", "com/ss/android/ugc/aweme/optimize/AVServiceInitOptAB", "ExpGroup2", false)) {
            Keva keva = C765350TtS.LIZ;
            TENativeLibsLoader.setLibraryHooker(C765340TtR.LIZ);
        }
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(407));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 247));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 246));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(182));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(250));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(449));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(409));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(448));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 245));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(136));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 275));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(429));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(251));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(436));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 276));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(183));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(357));
        this.LJIJ = ComposerServiceImpl.LJI;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(355));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(351));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(135));
        this.LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(410));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 277));
        this.LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(354));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 244));
        this.LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(412));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(408));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(437));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(567));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(350));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 248));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(356));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(353));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(252));
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(411));
        this.LJJIJL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(333));
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(352));
        this.LJJIL = "So decompress: asyncService";
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final void setStartLivePageSize2Camera(int i) {
        C2317371Fga.LJJIIZI = i;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IExternalImageTemplateService imageTemplateService(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new ExternalImageTemplateService(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final IVESdkServiceForMiniApp veSdkServiceForMiniApp(final String workSpace) {
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        return new IVESdkServiceForMiniApp(workSpace) { // from class: X.0vjw
            public final VEEditor LIZ;

            @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
            public final int run(String str, IVideoEditorListener iVideoEditorListener) {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
            public final boolean cancel() {
                this.LIZ.stop();
                return true;
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
            public final void destroy() {
                this.LIZ.destroy();
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
            public final int prepare() {
                return this.LIZ.prepare();
            }

            {
                Intrinsics.checkNotNullParameter(workSpace, "workSpace");
                this.LIZ = new VEEditor(workSpace);
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
            public final void initVesdk(Context context, String workSpace2) throws NoSuchMethodException, SecurityException {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(workSpace2, "workSpace");
                VESDK.init(context, workSpace2);
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
            public final boolean compile(String outputPath, Size outSize, final IVideoEditorListener iVideoEditorListener) {
                Intrinsics.checkNotNullParameter(outputPath, "outputPath");
                Intrinsics.checkNotNullParameter(outSize, "outSize");
                VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
                builder.setVideoRes(outSize.getWidth(), outSize.getHeight());
                return this.LIZ.compile(outputPath, null, builder.build(), new VEListener.VEEditorCompileListener() { // from class: X.0vjx
                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileDone() {
                        IVideoEditorListener iVideoEditorListener2 = iVideoEditorListener;
                        if (iVideoEditorListener2 != null) {
                            iVideoEditorListener2.onCompileDone();
                        }
                    }

                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileProgress(float f) {
                        IVideoEditorListener iVideoEditorListener2 = iVideoEditorListener;
                        if (iVideoEditorListener2 != null) {
                            iVideoEditorListener2.onProgress(f);
                        }
                    }

                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileError(int i, int i2, float f, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        IVideoEditorListener iVideoEditorListener2 = iVideoEditorListener;
                        if (iVideoEditorListener2 != null) {
                            iVideoEditorListener2.onCompileError(i, i2, f, msg);
                        }
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
            public final int addAudioTrack(String audioPath, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(audioPath, "audioPath");
                return this.LIZ.addAudioTrack(audioPath, i, i2, i3, i4, false);
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
            public final int addImageSticker(String path, float f, float f2, float f3, float f4) {
                Intrinsics.checkNotNullParameter(path, "path");
                return this.LIZ.addImageSticker(path, f, f2, f3, f4);
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
            public final int init(String[] videoPaths, int[] trimIn, int[] trimOut, String[] strArr, float[] speeds) {
                Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
                Intrinsics.checkNotNullParameter(trimIn, "trimIn");
                Intrinsics.checkNotNullParameter(trimOut, "trimOut");
                Intrinsics.checkNotNullParameter(speeds, "speeds");
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PublishOpt SDKServiceImpl split editor init path=");
                sb.append(videoPaths);
                C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
                return this.LIZ.init2(videoPaths, trimIn, trimOut, null, null, null, null, speeds, null, null, VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final void asyncService(String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        asyncServiceWithOutPanel(entry, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final void asyncServiceWithOutPanel(String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        c1766590vxm.LIZ(application).LIZ();
        callback.onLoad((ExternalAsyncServiceImpl) this.LJIIIIZZ.getValue(), 100L);
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final void asyncService(Context context, String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        asyncServiceWithOutPanel(entry, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final void asyncServiceForMainRecordService(Context context, String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onLoad((ExternalAsyncServiceImpl) this.LJIIIIZZ.getValue(), 100L);
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService
    public final void asyncServiceWithActivity(Context context, String entry, IExternalService.ServiceLoadCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        asyncServiceWithOutPanel(entry, callback);
    }
}
