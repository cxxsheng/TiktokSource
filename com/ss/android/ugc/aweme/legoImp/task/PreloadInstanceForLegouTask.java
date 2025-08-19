package com.ss.android.ugc.aweme.legoImp.task;

import android.content.Context;
import com.bytedance.android.shopping.api.mall.IECMallHostService;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.learning.api.ILearningService;
import com.bytedance.ies.ugc.aweme.photos.service.IPhotosService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.novel.open_novel_api.service.INovelHomepageService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.IExploreService;
import com.example.ug.explore.api.widget.IWidgetService;
import com.ss.android.ugc.aweme.IMicroAppService;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService;
import com.ss.android.ugc.aweme.api.IHomepageComplexService;
import com.ss.android.ugc.aweme.api.IHomepageDetailService;
import com.ss.android.ugc.aweme.api.IHomepageMonitorService;
import com.ss.android.ugc.aweme.api.IHomepageOptimizeService;
import com.ss.android.ugc.aweme.closefriends.service.IMomentService;
import com.ss.android.ugc.aweme.commerce.service.IMallLandingService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.contact.api.IContactService;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.explore.ExploreExtService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarService;
import com.ss.android.ugc.aweme.feed.api.IFeedModuleService;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.WsActivityListenerService;
import com.ss.android.ugc.aweme.frontier.ws.WsMessageService;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.hotsoon.flame.IFlamePendant;
import com.ss.android.ugc.aweme.im.service.IIMLandingService;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.main.IMainPageExperimentService;
import com.ss.android.ugc.aweme.main.experiment.IHomepageExperimentService;
import com.ss.android.ugc.aweme.main.landing.ILandingService;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import com.ss.android.ugc.aweme.main.landing.push.IPushLandingService;
import com.ss.android.ugc.aweme.modeo.IModeoInit;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginServiceImpl;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.aweme.push.ITrackPushGdLabelManger;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.service.IRelationService;
import com.ss.android.ugc.aweme.service.TabChangeService;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.IBusinessComponentService;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.specact.f2.IFestivalF2;
import com.ss.android.ugc.aweme.specact.legacy.ISpecActService;
import com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.teen.api.ITeenInnerService;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import dmt.viewpager.ICustomViewPagerInvoker;
import dmt.viewpager.IJatoBoostInvoker;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes.dex */
public final class PreloadInstanceForLegouTask implements LegoTask {
    public static final Lazy<Set<String>> a = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(166));
    public static final Lazy<Set<String>> b = LazyKt__LazyJVMKt.lazy((PreloadInstanceForLegouTask$Companion$preloadSystemServiceSet$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceForLegouTask$Companion$preloadSystemServiceSet$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            return SetsKt__SetsKt.setOf((Object[]) new String[]{"activity", "notification", "content_capture", "input_method", "audio", "display"});
        }
    });
    public static final Lazy<Set<Pair<String, Integer>>> c = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(455));
    public static final Lazy<Set<Pair<String, Integer>>> d = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1237));

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    public static abstract class BackgroundTask implements LegoTask {
        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Condition getCondition() {
            return LegoTask.CC.$default$getCondition(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ int getPriority() {
            return LegoTask.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ScheduleType getScheduleType() {
            return LegoTask.CC.$default$getScheduleType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ int getState() {
            return LegoTask.CC.$default$getState(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Worker getWorker() {
            LegoComponent.CC.$default$getWorker(this);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ String key() {
            return getClass().getSimpleName();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ ProcessType process() {
            return ProcessType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ boolean serialExecute() {
            return LegoTask.CC.$default$serialExecute(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final int targetProcess() {
            return 1;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.BACKGROUND;
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (context == null) {
            return;
        }
        ILegouExperimentService iLegouExperimentServiceLJIJJ = LegouExperimentServiceDefault.LJIJJ();
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        iLegouExperimentServiceLJIJJ.LIZJ();
        transaction.add((LegoTask) new BackgroundTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceForLegouTask$realRun$1$2
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context2) {
                new Runnable() { // from class: X.1DVb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ILegouExperimentService iLegouExperimentServiceLJIJJ2 = LegouExperimentServiceDefault.LJIJJ();
                        try {
                            MiraPluginServiceImpl.LJIIIZ();
                            iLegouExperimentServiceLJIJJ2.LJIIIZ();
                            ServiceManager serviceManager = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExploreService.class));
                            ServiceManager serviceManager2 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(IIMLandingService.class));
                            ServiceManager serviceManager3 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager3, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager3, Reflection.getOrCreateKotlinClass(WsMessageService.class));
                            ServiceManager serviceManager4 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager4, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager4, Reflection.getOrCreateKotlinClass(IHomepageDetailService.class));
                            ServiceManager serviceManager5 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager5, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager5, Reflection.getOrCreateKotlinClass(IPerfService.class));
                            ServiceManager serviceManager6 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager6, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager6, Reflection.getOrCreateKotlinClass(IDeepLinkService.class));
                            ServiceManager serviceManager7 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager7, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager7, Reflection.getOrCreateKotlinClass(IPushApi.class));
                            ServiceManager serviceManager8 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager8, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager8, Reflection.getOrCreateKotlinClass(IRelationService.class));
                            ServiceManager serviceManager9 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager9, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager9, Reflection.getOrCreateKotlinClass(IMicroAppService.class));
                            ServiceManager serviceManager10 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager10, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager10, Reflection.getOrCreateKotlinClass(IWidgetService.class));
                            ServiceManager serviceManager11 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager11, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager11, Reflection.getOrCreateKotlinClass(IOpenplatformService.class));
                            ServiceManager serviceManager12 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager12, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager12, Reflection.getOrCreateKotlinClass(ICommonFeedService.class));
                            iLegouExperimentServiceLJIJJ2.LJIIL();
                            ServiceManager serviceManager13 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager13, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager13, Reflection.getOrCreateKotlinClass(IAVServiceProxy.class));
                            ServiceManager serviceManager14 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager14, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager14, Reflection.getOrCreateKotlinClass(IModeoInit.class));
                            ServiceManager serviceManager15 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager15, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager15, Reflection.getOrCreateKotlinClass(IECMallHostService.class));
                            ServiceManager serviceManager16 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager16, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager16, Reflection.getOrCreateKotlinClass(ISearchService.class));
                            ServiceManager serviceManager17 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager17, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager17, Reflection.getOrCreateKotlinClass(ILearningService.class));
                            ServiceManager serviceManager18 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager18, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager18, Reflection.getOrCreateKotlinClass(IFamiliarService.class));
                            ServiceManager serviceManager19 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager19, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager19, Reflection.getOrCreateKotlinClass(ShareExtService.class));
                            ServiceManager serviceManager20 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager20, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager20, Reflection.getOrCreateKotlinClass(ExploreExtService.class));
                            ServiceManager serviceManager21 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager21, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager21, Reflection.getOrCreateKotlinClass(IProfileService.class));
                            ServiceManager serviceManager22 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager22, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager22, Reflection.getOrCreateKotlinClass(IHomepageExperimentService.class));
                            ServiceManager serviceManager23 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager23, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager23, Reflection.getOrCreateKotlinClass(IFeedModuleService.class));
                            ServiceManager serviceManager24 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager24, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager24, Reflection.getOrCreateKotlinClass(WsActivityListenerService.class));
                            ServiceManager serviceManager25 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager25, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager25, Reflection.getOrCreateKotlinClass(IAdDownloadService.class));
                            ServiceManager serviceManager26 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager26, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager26, Reflection.getOrCreateKotlinClass(ISpecActUtil.class));
                            ServiceManager serviceManager27 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager27, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager27, Reflection.getOrCreateKotlinClass(IHomepageComplexService.class));
                            ServiceManager serviceManager28 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager28, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager28, Reflection.getOrCreateKotlinClass(InterfaceC23585095w.class));
                            ServiceManager serviceManager29 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager29, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager29, Reflection.getOrCreateKotlinClass(ILandingService.class));
                            ServiceManager serviceManager30 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager30, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager30, Reflection.getOrCreateKotlinClass(IPushLandingService.class));
                            ServiceManager serviceManager31 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager31, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager31, Reflection.getOrCreateKotlinClass(IBootLandingService.class));
                            ServiceManager serviceManager32 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager32, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager32, Reflection.getOrCreateKotlinClass(IMainPageExperimentService.class));
                            ServiceManager serviceManager33 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager33, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager33, Reflection.getOrCreateKotlinClass(INotificationManager.class));
                            ServiceManager serviceManager34 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager34, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager34, Reflection.getOrCreateKotlinClass(IGlobalAcViewModel.class));
                            ServiceManager serviceManager35 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager35, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager35, Reflection.getOrCreateKotlinClass(IPushParamsManager.class));
                            ServiceManager serviceManager36 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager36, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager36, Reflection.getOrCreateKotlinClass(ITrackPushGdLabelManger.class));
                            ServiceManager serviceManager37 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager37, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager37, Reflection.getOrCreateKotlinClass(IBusinessComponentService.class));
                            ServiceManager serviceManager38 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager38, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager38, Reflection.getOrCreateKotlinClass(TabChangeService.class));
                            ServiceManager serviceManager39 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager39, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager39, Reflection.getOrCreateKotlinClass(IFlamePendant.class));
                            ServiceManager serviceManager40 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager40, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager40, Reflection.getOrCreateKotlinClass(IXrtcProxyService.class));
                            ServiceManager serviceManager41 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager41, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager41, Reflection.getOrCreateKotlinClass(IJatoBoostInvoker.class));
                            ServiceManager serviceManager42 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager42, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager42, Reflection.getOrCreateKotlinClass(ICustomViewPagerInvoker.class));
                            ServiceManager serviceManager43 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager43, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager43, Reflection.getOrCreateKotlinClass(IParentalPlatformService.class));
                            ServiceManager serviceManager44 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager44, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager44, Reflection.getOrCreateKotlinClass(IContactService.class));
                            ServiceManager serviceManager45 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager45, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager45, Reflection.getOrCreateKotlinClass(IMomentService.class));
                            ServiceManager serviceManager46 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager46, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager46, Reflection.getOrCreateKotlinClass(IGrowthShoppingService.class));
                            ServiceManager serviceManager47 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager47, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager47, Reflection.getOrCreateKotlinClass(INovelHomepageService.class));
                            ServiceManager serviceManager48 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager48, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager48, Reflection.getOrCreateKotlinClass(IMallLandingService.class));
                            ServiceManager serviceManager49 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager49, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager49, Reflection.getOrCreateKotlinClass(ISpecActService.class));
                            ServiceManager serviceManager50 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager50, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager50, Reflection.getOrCreateKotlinClass(IECMallOpenService.class));
                            ServiceManager serviceManager51 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager51, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager51, Reflection.getOrCreateKotlinClass(ICleanModeExecutor.class));
                            ServiceManager serviceManager52 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager52, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager52, Reflection.getOrCreateKotlinClass(ISpecActService.class));
                            ServiceManager serviceManager53 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager53, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager53, Reflection.getOrCreateKotlinClass(IFestivalF2.class));
                            ServiceManager serviceManager54 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager54, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager54, Reflection.getOrCreateKotlinClass(IHomepageOptimizeService.class));
                            ServiceManager serviceManager55 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager55, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager55, Reflection.getOrCreateKotlinClass(IHomepageMonitorService.class));
                            ServiceManager serviceManager56 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager56, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager56, Reflection.getOrCreateKotlinClass(ITeenInnerService.class));
                            ServiceManager serviceManager57 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager57, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager57, Reflection.getOrCreateKotlinClass(ICoinShareManagerService.class));
                            ServiceManager serviceManager58 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager58, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager58, Reflection.getOrCreateKotlinClass(IPhotosService.class));
                            ServiceManager serviceManager59 = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager59, "get(...)");
                            ServiceManagerExt.getOrNull(serviceManager59, Reflection.getOrCreateKotlinClass(QrCodeScanService.class));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.new96", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th);
                        }
                    }
                }.run();
            }
        });
        transaction.commit();
    }
}
