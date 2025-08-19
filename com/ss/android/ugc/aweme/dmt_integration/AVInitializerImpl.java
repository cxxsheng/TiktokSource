package com.ss.android.ugc.aweme.dmt_integration;

import X.C01DQ;
import X.C0GCT;
import X.C0GHI;
import X.C0QNU;
import X.C0RK8;
import X.C0RZF;
import X.C0S1Y;
import X.C0S6X;
import X.C1257840ijD;
import X.C1289670jYY;
import X.C1773190w8Q;
import X.C1795780wir;
import X.C1882920yzP;
import X.C1900560zRr;
import X.C1FA3;
import X.C1FCW;
import X.C1FCX;
import X.C1FCY;
import X.C1FCZ;
import X.C1FDU;
import X.C1FJO;
import X.C1FJP;
import X.C1G59;
import X.C2268221DjV;
import X.C2313281FZz;
import X.C2313301Fa1;
import X.C2317371Fga;
import X.C373801Qn;
import X.C385001Uv;
import X.C530450KkS;
import X.C637020Orx;
import X.C677870Qbe;
import X.C690340Qvl;
import X.C704300RdB;
import X.C726150STq;
import X.C744860T3p;
import X.C747940TFl;
import X.C756890Tfo;
import X.C756900Tfp;
import X.C765500Tth;
import X.InterfaceC1377350lpy;
import X.InterfaceC1386240m4J;
import X.InterfaceC1388040m7D;
import X.InterfaceC1396420mKj;
import X.InterfaceC1880970ywG;
import X.InterfaceC1882800yzD;
import X.InterfaceC1882830yzG;
import X.InterfaceC1883190yzq;
import X.InterfaceC1883220yzt;
import X.InterfaceC1893030zFi;
import X.InterfaceC2285161EPv;
import X.InterfaceC2313291Fa0;
import X.InterfaceC2313331Fa4;
import X.InterfaceC2313521FaN;
import X.InterfaceC2313551FaQ;
import X.InterfaceC2314331Fbg;
import X.InterfaceC2318561FiV;
import X.InterfaceC637030Ory;
import X.InterfaceC675770QVw;
import X.InterfaceC680200QfP;
import X.InterfaceC683440Qkd;
import X.InterfaceC689690Qui;
import X.InterfaceC689700Quj;
import X.InterfaceC694340R5h;
import X.InterfaceC697670RIc;
import X.InterfaceC699930RQu;
import X.InterfaceC700950RUs;
import X.InterfaceC701290RWa;
import X.InterfaceC709090Rku;
import X.InterfaceC718480S0d;
import X.InterfaceC765020Tsv;
import X.InterfaceC831610Wd2;
import Y.AObjectS140S0000000_50;
import Y.AObjectS289S0000000_37;
import Y.AObjectS52S0000000_50;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import androidx.core.app.JobIntentService;
import androidx.fragment.app.FragmentActivity;
import com.bef.effectsdk.effectupdate.EffectUpdateRunner;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aicreation.AICreationPrefetchByWsEnable;
import com.ss.android.ugc.aweme.album.AlbumKitInitializer;
import com.ss.android.ugc.aweme.closefriends.impls.MomentInternalApiImpl;
import com.ss.android.ugc.aweme.closefriends.impls.MomentInternalApiProviderServiceImpl;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModelExtensionKt;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit;
import com.ss.android.ugc.aweme.experiment.CommonStackTraceExp;
import com.ss.android.ugc.aweme.experiment.InitCukaieOptAB;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.external.ChallengeServiceImpl;
import com.ss.android.ugc.aweme.external.CommentServiceImpl;
import com.ss.android.ugc.aweme.external.download.SubscribeDownloadEventTask;
import com.ss.android.ugc.aweme.external.prefetch.AIGCPrefetchByWsTask;
import com.ss.android.ugc.aweme.fastpublish.permission.SimpleStepsPermissionViewModel;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil;
import com.ss.android.ugc.aweme.modeo.IModeoInit;
import com.ss.android.ugc.aweme.navigation.StickerNavigationProviderServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.poi.content.record.PoiRecordFactory;
import com.ss.android.ugc.aweme.property.AutoTestImageEffectMock;
import com.ss.android.ugc.aweme.record.PageFactoryContainer;
import com.ss.android.ugc.aweme.services.AVInitializerConfigProviderServiceImpl;
import com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl;
import com.ss.android.ugc.aweme.services.CreativexLibRuntimeInitConfigServiceImpl;
import com.ss.android.ugc.aweme.services.IAVInitializer;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy;
import com.ss.android.ugc.aweme.services.NLECreativeExpProviderServiceImpl;
import com.ss.android.ugc.aweme.services.comment.ICommentInfiniService;
import com.ss.android.ugc.aweme.services.external.IChallengeService;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.IXEmojiService;
import com.ss.android.ugc.aweme.services.storage.AVStorageManagerImpl;
import com.ss.android.ugc.aweme.servicimpl.IMStoryServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.AIGCRecordFactory;
import com.ss.android.ugc.aweme.session.DataSessionPool;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.config.UserInitCameraFacing;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.mapping.AVChallengeMappingKt;
import com.ss.android.ugc.aweme.shortvideo.mapping.TimeSpeedModelExtensionMappingKt;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.ui.EditDraftIntentKtxKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleActionSheetFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleSnackBarFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.tools.AVViewConfig;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.launcher.Cukaie;
import com.ss.android.ugc.tools.performance.ALSComponentMonitor;
import com.ss.android.ugc.tools.performance.PerformanceExperimentDependWrapper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.view.style.StyleCentre;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import dmt.av.video.editorfactory.NLECreativeExperiment;
import dmt.av.video.loader.TELibraryLoaderManager;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public class AVInitializerImpl implements IAVInitializer {
    public static boolean LJI;
    public static boolean LJII;
    public static volatile AVInitializerImpl LJIIIIZZ;
    public volatile AtomicBoolean LIZ = new AtomicBoolean(false);
    public volatile AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public AVInitializerConfigProviderServiceImpl LIZJ = null;
    public CreativexLibRuntimeInitConfigServiceImpl LIZLLL = null;
    public CreativexLibApiInitConfigProviderServiceImpl LJ = null;
    public NLECreativeExpProviderServiceImpl LJFF = null;

    public static AVInitializerImpl LIZJ() {
        if (LJIIIIZZ == null) {
            synchronized (AVInitializerImpl.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new AVInitializerImpl();
                }
            }
        }
        return LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVInitializer
    public final void preloadShortVideoConfig() {
        ShortVideoConfig.preload();
    }

    public static boolean LJI() {
        new AObjectS52S0000000_50(2);
        return LJII;
    }

    public final AVInitializerConfigProviderServiceImpl LIZLLL() {
        if (this.LIZJ == null) {
            this.LIZJ = new AVInitializerConfigProviderServiceImpl();
        }
        return this.LIZJ;
    }

    public final CreativexLibApiInitConfigProviderServiceImpl LJ() {
        if (this.LJ == null) {
            this.LJ = new CreativexLibApiInitConfigProviderServiceImpl();
        }
        return this.LJ;
    }

    public final CreativexLibRuntimeInitConfigServiceImpl LJFF() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new CreativexLibRuntimeInitConfigServiceImpl();
        }
        return this.LIZLLL;
    }

    public static IAVInitializer LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAVInitializer.class, false);
        if (serviceFromMap != null) {
            return (IAVInitializer) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.IAVInitializer
    public final void initAvEnv(Application application) {
        initAvEnv(application, false);
    }

    @Override // com.ss.android.ugc.aweme.services.IAVInitializer
    public final void initialize(Application application) {
        initialize(application, false);
    }

    @Override // com.ss.android.ugc.aweme.services.IAVInitializer
    public final void ensureInitialize(Application application) {
        if (!this.LIZIZ.get() || this.LIZ.get()) {
            return;
        }
        initialize(application);
    }

    @Override // com.ss.android.ugc.aweme.services.IAVInitializer
    public final void preload(Application application) {
        if (!this.LIZIZ.get()) {
            return;
        }
        C2268221DjV.LIZ().LIZ().LIZ(new AVStorageManagerImpl());
        ShortVideoConfig.preload();
    }

    public static void LIZ(Boolean bool, Map map) {
        Object obj;
        String str;
        String str2;
        Integer num = C1289670jYY.LJ;
        int iIntValue = num.intValue();
        LikeCollectionType likeCollectionType = LikeCollectionType.LIKE_VIDEO;
        if (iIntValue != likeCollectionType.getType() && num.intValue() != LikeCollectionType.COLLECTION_VIDEO.getType()) {
            if (num.intValue() != LikeCollectionType.DEFAULT_TYPE.getType()) {
                for (LikeCollectionType likeCollectionType2 : LikeCollectionType.values()) {
                    if (bool.booleanValue()) {
                        str = "previous_tab";
                    } else {
                        str = "shoot_previous_tab";
                    }
                    if (bool.booleanValue()) {
                        str2 = "previous_page";
                    } else {
                        str2 = "shoot_previous_page";
                    }
                    if (likeCollectionType2.getType() == num.intValue()) {
                        map.put(str, likeCollectionType2.getPreviousTabDesc());
                        map.put(str2, "personal_homepage");
                    }
                }
                return;
            }
            return;
        }
        int iIntValue2 = C1289670jYY.LJ.intValue();
        int type = likeCollectionType.getType();
        String str3 = ProfileManager.VERSION;
        if (iIntValue2 != type) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_like_tab", obj);
        if (C1289670jYY.LJ.intValue() != LikeCollectionType.COLLECTION_VIDEO.getType()) {
            str3 = "0";
        }
        map.put("is_collection_tab", str3);
    }

    @Override // com.ss.android.ugc.aweme.services.IAVInitializer
    public final void initAvEnv(Application application, boolean z) {
        InterfaceC699930RQu logger;
        Application application2 = application;
        C0RK8 c0rk8 = C0RK8.LIZIZ;
        C1G59.LJIILIIL(c0rk8, "AVInitializerImpl initAvEnv invoke start");
        C704300RdB.LIZ(ApplicationHolder.getApplication());
        if (!z) {
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            C1G59.LJIILIIL(c530450KkS, "AVInitializerImpl try to initAvEnv");
            if (application2 == null && ApplicationHolder.getCurrentActivity() != null) {
                C1G59.LJIILIIL(c530450KkS, "AVInitializerImpl do initialize application get again");
                application2 = ApplicationHolder.getCurrentActivity().getApplication();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AVInitializerImpl do initialize application=");
            sb.append(application2);
            C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
            InterfaceC765020Tsv iAVEnvApi = LIZLLL().getIAVEnvApi();
            Preconditions.checkNotNull(application2);
            C2268221DjV.LIZ = application2;
            Preconditions.checkNotNull(iAVEnvApi);
            C2268221DjV.LIZIZ = iAVEnvApi;
            new MomentInternalApiProviderServiceImpl();
            C1795780wir.LIZ = new MomentInternalApiImpl();
        }
        if (!z) {
            C530450KkS c530450KkS2 = C530450KkS.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bind IFoundationAVService: ");
            sb2.append(IFoundationAVService.class.hashCode());
            C1G59.LJIILIIL(c530450KkS2, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("bind IFoundationAVServiceProxy: ");
            sb3.append(IFoundationAVServiceProxy.class.hashCode());
            C1G59.LJIILIIL(c530450KkS2, StringBuilderCache.release(sb3));
            C0RZF navigator = LIZLLL().getCameraClientNavigator();
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            C756900Tfp.LIZ = navigator;
            new StickerNavigationProviderServiceImpl();
            C1FDU.LIZ = new C690340Qvl();
            InterfaceC697670RIc stickPointManager = LIZLLL().getIStickPointService();
            Intrinsics.checkNotNullParameter(stickPointManager, "stickPointManager");
            C756890Tfo.LIZ = stickPointManager;
            RuntimeBehaviorManager.LJFF.setValue(RuntimeBehaviorManager.LIZ, RuntimeBehaviorManager.LIZIZ[0], LIZLLL().getBehaviorReporter());
        }
        Lazy lazy = UserInitCameraFacing.LIZ;
        long updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
        if (UserInitCameraFacing.LIZIZ().getLong("CAMERA_FACING_VERSION", -1L) != updateVersionCode) {
            UserInitCameraFacing.LIZIZ().storeLong("CAMERA_FACING_VERSION", updateVersionCode);
            UserInitCameraFacing.LIZIZ().storeBoolean("CAMERA_FACING_VERSION_UPDATED", true);
        }
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(0))).booleanValue()) {
            TELibraryLoaderManager.LJFF.LIZ(application2).LIZ();
        }
        if (!z) {
            Function1<InterfaceC2313291Fa0, Unit> block = LJFF().getIAppLaunchHandlerBlock();
            AtomicBoolean atomicBoolean = Cukaie.LIZ;
            Intrinsics.checkNotNullParameter(block, "block");
            Lazy lazy2 = Cukaie.LIZIZ;
            C2313281FZz c2313281FZz = (C2313281FZz) lazy2.getValue();
            c2313281FZz.getClass();
            c2313281FZz.LJII = block;
            Function1<C1FCZ, Unit> block2 = LJFF().getIStyleLaunchHandlerBlock();
            Intrinsics.checkNotNullParameter(block2, "block");
            Lazy lazy3 = Cukaie.LIZJ;
            C1FCY c1fcy = (C1FCY) lazy3.getValue();
            c1fcy.getClass();
            c1fcy.LIZLLL = block2;
            Function1<InterfaceC700950RUs, Unit> block3 = LJFF().getILogLaunchHandlerBlock();
            Intrinsics.checkNotNullParameter(block3, "block");
            Lazy lazy4 = Cukaie.LIZLLL;
            C1FCW c1fcw = (C1FCW) lazy4.getValue();
            c1fcw.getClass();
            c1fcw.LIZIZ = block3;
            Function1<InterfaceC2313331Fa4, Unit> block4 = LJFF().getIModelLaunchHandlerBlock();
            Intrinsics.checkNotNullParameter(block4, "block");
            C2313301Fa1 c2313301Fa1LIZ = Cukaie.LIZ();
            c2313301Fa1LIZ.getClass();
            c2313301Fa1LIZ.LIZLLL = block4;
            C530450KkS c530450KkS3 = C530450KkS.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("AVInitializerImpl Cukaie launch ");
            Lazy lazy5 = InitCukaieOptAB.LIZ;
            sb4.append(((Boolean) lazy5.getValue()).booleanValue());
            C1G59.LIZJ(c530450KkS3, StringBuilderCache.release(sb4));
            boolean zBooleanValue = ((Boolean) lazy5.getValue()).booleanValue();
            if (Cukaie.LIZ.compareAndSet(false, true)) {
                C2313281FZz c2313281FZz2 = (C2313281FZz) lazy2.getValue();
                c2313281FZz2.getClass();
                CukaieManifest cukaieManifest = CukaieManifest.LIZ;
                cukaieManifest.getClass();
                C1257840ijD c1257840ijD = CukaieManifest.LJIIIZ;
                KProperty<?>[] kPropertyArr = CukaieManifest.LIZIZ;
                c1257840ijD.setValue(cukaieManifest, kPropertyArr[7], c2313281FZz2);
                C1900560zRr c1900560zRr = new InterfaceC1880970ywG() { // from class: X.0zRr
                    @Override // X.InterfaceC1880970ywG
                    public final Application getApplication() {
                        return CukaieManifest.LIZ();
                    }
                };
                FileAdapterUtils fileAdapterUtils = FileAdapterUtils.LIZ;
                fileAdapterUtils.getClass();
                C1257840ijD c1257840ijD2 = FileAdapterUtils.LJII;
                KProperty<?>[] kPropertyArr2 = FileAdapterUtils.LIZIZ;
                c1257840ijD2.setValue(fileAdapterUtils, kPropertyArr2[3], c1900560zRr);
                if (!zBooleanValue) {
                    c2313281FZz2.LJIIIIZZ();
                    Application application3 = c2313281FZz2.LIZ;
                    if (application3 != null) {
                        CukaieManifest.LIZJ.setValue(cukaieManifest, kPropertyArr[0], application3);
                        fileAdapterUtils.getClass();
                        FileAdapterUtils.LIZJ.setValue(fileAdapterUtils, kPropertyArr2[0], application3);
                    }
                    c2313281FZz2.LJIIIIZZ();
                    Boolean bool = c2313281FZz2.LIZIZ;
                    if (bool != null) {
                        CukaieManifest.LIZLLL.setValue(cukaieManifest, kPropertyArr[1], Boolean.valueOf(bool.booleanValue()));
                    }
                    c2313281FZz2.LJIIIIZZ();
                    Gson gson = c2313281FZz2.LIZLLL;
                    if (gson != null) {
                        CukaieManifest.LJ.setValue(cukaieManifest, kPropertyArr[2], gson);
                    }
                    c2313281FZz2.LJIIIIZZ();
                    InterfaceC1377350lpy interfaceC1377350lpy = c2313281FZz2.LJ;
                    if (interfaceC1377350lpy != null) {
                        CukaieManifest.LJFF.setValue(cukaieManifest, kPropertyArr[3], interfaceC1377350lpy);
                    }
                    c2313281FZz2.LJIIIIZZ();
                    InterfaceC694340R5h interfaceC694340R5h = c2313281FZz2.LJFF;
                    if (interfaceC694340R5h != null) {
                        CukaieManifest.LJII.setValue(cukaieManifest, kPropertyArr[5], interfaceC694340R5h);
                    }
                    c2313281FZz2.LJIIIIZZ();
                    C0GCT c0gct = c2313281FZz2.LJI;
                    if (c0gct != null) {
                        CukaieManifest.LJI.setValue(cukaieManifest, kPropertyArr[4], c0gct);
                    }
                }
                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                c1773190w8Q.getClass();
                C1257840ijD<InterfaceC2313291Fa0> c1257840ijD3 = CukaieToast.LJI;
                KProperty<?>[] kPropertyArr3 = C1773190w8Q.LIZ;
                c1257840ijD3.setValue(c1773190w8Q, kPropertyArr3[1], c2313281FZz2);
                if (!zBooleanValue) {
                    c2313281FZz2.LJIIIIZZ();
                    C1FA3 c1fa3 = c2313281FZz2.LIZJ;
                    if (c1fa3 != null) {
                        CukaieToast.LJFF.setValue(c1773190w8Q, kPropertyArr3[0], c1fa3);
                    }
                }
                C1FCY c1fcy2 = (C1FCY) lazy3.getValue();
                c1fcy2.getClass();
                StyleCentre styleCentre = StyleCentre.LIZ;
                styleCentre.getClass();
                C1257840ijD c1257840ijD4 = StyleCentre.LJ;
                KProperty<?>[] kPropertyArr4 = StyleCentre.LIZIZ;
                c1257840ijD4.setValue(styleCentre, kPropertyArr4[2], c1fcy2);
                if (!zBooleanValue) {
                    c1fcy2.LJFF();
                    Function0<? extends Typeface> function0 = c1fcy2.LIZIZ;
                    if (function0 != null) {
                        StyleCentre.LIZLLL.setValue(styleCentre, kPropertyArr4[1], function0);
                    }
                    c1fcy2.LJFF();
                    InterfaceC831610Wd2 interfaceC831610Wd2 = c1fcy2.LIZ;
                    if (interfaceC831610Wd2 != null) {
                        StyleCentre.LIZJ.setValue(styleCentre, kPropertyArr4[0], interfaceC831610Wd2);
                    }
                }
                C1FCX c1fcx = AVViewConfig.LJII;
                c1fcx.getClass();
                AVViewConfig.LJIIIZ.setValue(c1fcx, C1FCX.LIZ[0], c1fcy2);
                if (!zBooleanValue && AVViewConfig.LJIIJ.compareAndSet(false, true)) {
                    c1fcy2.LJFF();
                    Function1<? super AVViewConfig, Unit> function1 = c1fcy2.LIZJ;
                    if (function1 != null) {
                        function1.invoke(c1fcx.LIZ());
                    }
                }
                C1FCW c1fcw2 = (C1FCW) lazy4.getValue();
                c1fcw2.getClass();
                CukaieManifest.LJIIJ.setValue(cukaieManifest, kPropertyArr[8], c1fcw2);
                if (!zBooleanValue && (logger = c1fcw2.getLogger()) != null) {
                    CukaieManifest.LJIIIIZZ.setValue(cukaieManifest, kPropertyArr[6], logger);
                }
                final C2313301Fa1 c2313301Fa1LIZ2 = Cukaie.LIZ();
                if (zBooleanValue) {
                    c2313301Fa1LIZ2.getClass();
                    C637020Orx c637020Orx = (C637020Orx) TimeSpeedModelExtensionMappingKt.LIZ.getValue();
                    InterfaceC637030Ory interfaceC637030Ory = new InterfaceC637030Ory() { // from class: X.1Fa2
                        @Override // X.InterfaceC637030Ory
                        public final void LIZ(InterfaceC701290RWa mapping) {
                            Intrinsics.checkNotNullParameter(mapping, "mapping");
                            C2313301Fa1 c2313301Fa1 = c2313301Fa1LIZ2;
                            c2313301Fa1.LIZLLL();
                            Function1<? super InterfaceC701290RWa, Unit> function12 = c2313301Fa1.LIZ;
                            if (function12 != null) {
                                function12.invoke(mapping);
                            }
                        }
                    };
                    c637020Orx.getClass();
                    c637020Orx.LIZJ = interfaceC637030Ory;
                    C637020Orx c637020Orx2 = (C637020Orx) AVChallengeMappingKt.LIZ.getValue();
                    InterfaceC637030Ory interfaceC637030Ory2 = new InterfaceC637030Ory() { // from class: X.1Fa3
                        @Override // X.InterfaceC637030Ory
                        public final void LIZ(InterfaceC701290RWa mapping) {
                            Intrinsics.checkNotNullParameter(mapping, "mapping");
                            C2313301Fa1 c2313301Fa1 = c2313301Fa1LIZ2;
                            c2313301Fa1.LIZLLL();
                            Function1<? super InterfaceC701290RWa, Unit> function12 = c2313301Fa1.LIZIZ;
                            if (function12 != null) {
                                function12.invoke(mapping);
                            }
                        }
                    };
                    c637020Orx2.getClass();
                    c637020Orx2.LIZJ = interfaceC637030Ory2;
                } else {
                    c2313301Fa1LIZ2.LIZLLL();
                    Function1<? super InterfaceC701290RWa, Unit> function12 = c2313301Fa1LIZ2.LIZ;
                    if (function12 != null) {
                        function12.invoke(TimeSpeedModelExtensionMappingKt.LIZ.getValue());
                    }
                    c2313301Fa1LIZ2.LIZLLL();
                    Function1<? super InterfaceC701290RWa, Unit> function13 = c2313301Fa1LIZ2.LIZIZ;
                    if (function13 != null) {
                        function13.invoke(AVChallengeMappingKt.LIZ.getValue());
                    }
                }
                c2313301Fa1LIZ2.LIZLLL();
                Function1<? super C0S1Y, Unit> function14 = c2313301Fa1LIZ2.LIZJ;
                if (function14 != null) {
                    function14.invoke(StickerItemModelExtensionKt.LIZ.getValue());
                }
            }
            PerformanceExperimentDependWrapper performanceExperimentDependWrapper = PerformanceExperimentDependWrapper.LIZ;
            InterfaceC2314331Fbg depend = LJFF().getIPerformanceExperimentDepend();
            performanceExperimentDependWrapper.getClass();
            Intrinsics.checkNotNullParameter(depend, "depend");
            PerformanceExperimentDependWrapper.LIZJ.setValue(performanceExperimentDependWrapper, PerformanceExperimentDependWrapper.LIZIZ[0], depend);
        }
        if (LJI()) {
            String str = ALSComponentMonitor.LIZ;
            C1882920yzP.LIZ = new AObjectS289S0000000_37(0);
        }
        this.LIZIZ.set(true);
        C1G59.LJIILIIL(c0rk8, "AVInitializerImpl initAvEnv invoke end");
    }

    @Override // com.ss.android.ugc.aweme.services.IAVInitializer
    public final void initialize(final Application context, boolean z) {
        String channel;
        C0RK8 c0rk8 = C0RK8.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVInitializerImpl initialize start isOpt:");
        sb.append(z);
        C1G59.LJIILIIL(c0rk8, StringBuilderCache.release(sb));
        LJI = true;
        if (!z) {
            C704300RdB.LIZ(ApplicationHolder.getApplication());
            try {
                EffectUpdateRunner.instance().setDebugMode(LJI()).setDeviceID(DeviceidManager.INSTANCE.tryGetDeviceId()).setAppID(C765500Tth.LIZ()).setAppVersion(AppContextManager.INSTANCE.getVersionName()).build(C765500Tth.LIZIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dmt10.avi", "ini", "java/lang/Exception", ProfileManager.VERSION);
            }
            InterfaceC1883220yzt interceptor = LIZLLL().getICreativeMonitorInterceptor();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
            creativeMonitorExperiment2.getClass();
            CreativeMonitorExperiment.LIZJ.setValue(creativeMonitorExperiment2, CreativeMonitorExperiment.LIZIZ[0], interceptor);
            InterfaceC1388040m7D dialogService = LIZLLL().getICreativeStyleDialogService();
            CreativeStyleDialogFactory creativeStyleDialogFactory = CreativeStyleDialogFactory.LIZ;
            Intrinsics.checkNotNullParameter(dialogService, "dialogService");
            CreativeStyleDialogFactory creativeStyleDialogFactory2 = CreativeStyleDialogFactory.LIZ;
            creativeStyleDialogFactory2.getClass();
            CreativeStyleDialogFactory.LIZJ.setValue(creativeStyleDialogFactory2, CreativeStyleDialogFactory.LIZIZ[0], dialogService);
            InterfaceC1386240m4J service = LIZLLL().getICreativeStylePopoverService();
            CreativeStylePopoverFactory creativeStylePopoverFactory = CreativeStylePopoverFactory.LIZ;
            Intrinsics.checkNotNullParameter(service, "service");
            CreativeStylePopoverFactory creativeStylePopoverFactory2 = CreativeStylePopoverFactory.LIZ;
            creativeStylePopoverFactory2.getClass();
            CreativeStylePopoverFactory.LIZJ.setValue(creativeStylePopoverFactory2, CreativeStylePopoverFactory.LIZIZ[0], service);
            InterfaceC718480S0d actionSheetService = LIZLLL().getICreativeStyleActionSheetService();
            CreativeStyleActionSheetFactory creativeStyleActionSheetFactory = CreativeStyleActionSheetFactory.LIZ;
            Intrinsics.checkNotNullParameter(actionSheetService, "actionSheetService");
            CreativeStyleActionSheetFactory creativeStyleActionSheetFactory2 = CreativeStyleActionSheetFactory.LIZ;
            creativeStyleActionSheetFactory2.getClass();
            CreativeStyleActionSheetFactory.LIZJ.setValue(creativeStyleActionSheetFactory2, CreativeStyleActionSheetFactory.LIZIZ[0], actionSheetService);
            InterfaceC1883190yzq progressService = LIZLLL().getICreativeStyleProgressService();
            CreativeStyleProgressFactory creativeStyleProgressFactory = CreativeStyleProgressFactory.LIZ;
            Intrinsics.checkNotNullParameter(progressService, "progressService");
            CreativeStyleProgressFactory creativeStyleProgressFactory2 = CreativeStyleProgressFactory.LIZ;
            creativeStyleProgressFactory2.getClass();
            CreativeStyleProgressFactory.LIZJ.setValue(creativeStyleProgressFactory2, CreativeStyleProgressFactory.LIZIZ[0], progressService);
            InterfaceC1396420mKj toastService = LIZLLL().getICreativeStyleToastService();
            CreativeStyleToastFactory creativeStyleToastFactory = CreativeStyleToastFactory.LIZ;
            Intrinsics.checkNotNullParameter(toastService, "toastService");
            CreativeStyleToastFactory creativeStyleToastFactory2 = CreativeStyleToastFactory.LIZ;
            creativeStyleToastFactory2.getClass();
            CreativeStyleToastFactory.LIZJ.setValue(creativeStyleToastFactory2, CreativeStyleToastFactory.LIZIZ[0], toastService);
            InterfaceC2285161EPv snackBarService = LIZLLL().getICreativeStyleSnackBarService();
            CreativeStyleSnackBarFactory creativeStyleSnackBarFactory = CreativeStyleSnackBarFactory.LIZ;
            Intrinsics.checkNotNullParameter(snackBarService, "snackBarService");
            CreativeStyleSnackBarFactory creativeStyleSnackBarFactory2 = CreativeStyleSnackBarFactory.LIZ;
            creativeStyleSnackBarFactory2.getClass();
            CreativeStyleSnackBarFactory.LIZJ.setValue(creativeStyleSnackBarFactory2, CreativeStyleSnackBarFactory.LIZIZ[0], snackBarService);
            InterfaceC2318561FiV networkService = LIZLLL().getICreativeNetworkService();
            CreativeNetworkFactory creativeNetworkFactory = CreativeNetworkFactory.LIZ;
            Intrinsics.checkNotNullParameter(networkService, "networkService");
            CreativeNetworkFactory creativeNetworkFactory2 = CreativeNetworkFactory.LIZ;
            creativeNetworkFactory2.getClass();
            CreativeNetworkFactory.LIZJ.setValue(creativeNetworkFactory2, CreativeNetworkFactory.LIZIZ[0], networkService);
            MediaQueryBusinessManager.LIZIZ.getClass();
            MediaQueryBusinessManager mediaQueryBusinessManagerLIZ = C677870Qbe.LIZ();
            mediaQueryBusinessManagerLIZ.LIZ.setValue(mediaQueryBusinessManagerLIZ, MediaQueryBusinessManager.LIZJ[0], LJ().getQueryDataCallback());
            InterfaceC1893030zFi fileMetaInfoQueryCallback = LJ().getFileMetaInfoQueryCallback();
            FileMetaInfoQueryManager fileMetaInfoQueryManager = FileMetaInfoQueryManager.LIZ;
            fileMetaInfoQueryManager.getClass();
            C1257840ijD c1257840ijD = FileMetaInfoQueryManager.LIZLLL;
            KProperty<?>[] kPropertyArr = FileMetaInfoQueryManager.LIZIZ;
            c1257840ijD.setValue(fileMetaInfoQueryManager, kPropertyArr[1], fileMetaInfoQueryCallback);
            FileMetaInfoQueryManager.LIZJ.setValue(fileMetaInfoQueryManager, kPropertyArr[0], LJ().getIVESDKVideoMetaQueryService());
            FileMetaInfoQueryManager.LJ.setValue(fileMetaInfoQueryManager, kPropertyArr[2], LJ().getIMetaInfoConfig());
            InterfaceC1882800yzD iStyleRecommendConfig = LJ().getIStyleRecommendConfig();
            StyleRecommendTextManager styleRecommendTextManager = StyleRecommendTextManager.LIZ;
            styleRecommendTextManager.getClass();
            StyleRecommendTextManager.LIZJ.setValue(styleRecommendTextManager, StyleRecommendTextManager.LIZIZ[0], iStyleRecommendConfig);
            InterfaceC1882830yzG iFileAdapterConfig = LJ().getIFileAdapterConfig();
            FileAdapterUtils fileAdapterUtils = FileAdapterUtils.LIZ;
            fileAdapterUtils.getClass();
            C1257840ijD c1257840ijD2 = FileAdapterUtils.LJ;
            KProperty<?>[] kPropertyArr2 = FileAdapterUtils.LIZIZ;
            c1257840ijD2.setValue(fileAdapterUtils, kPropertyArr2[2], iFileAdapterConfig);
            FileAdapterUtils.LIZLLL.setValue(fileAdapterUtils, kPropertyArr2[1], LJ().getFileAdapterAndroidRErrorInfoReportCallback());
            FileAdapterUtils.LJIIIIZZ.setValue(fileAdapterUtils, kPropertyArr2[4], LJ().getIExtraImageMimeTypeProvider());
            FileAdapterUtils.LJIIIZ.setValue(fileAdapterUtils, kPropertyArr2[5], LJ().getIMediaMimeTypeParser());
        }
        ServiceManager.get().bind(InterfaceC689690Qui.class, new ServiceProvider() { // from class: X.0QpN
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new PageFactoryContainer();
            }
        });
        ServiceManager.get().bind(InterfaceC689700Quj.class, new ServiceProvider() { // from class: X.0Quo
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new InterfaceC689700Quj() { // from class: X.0Qun
                    @Override // X.InterfaceC689700Quj
                    public final void LIZ(ShortVideoContext shortVideoContext, AbstractC2274651Dts abstractC2274651Dts) {
                        Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
                        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                        C690300Qvh.LIZIZ(abstractC2274651Dts, AFLambdaS371S0000000_16.get$arr$(405));
                        C2274291DtI.LIZIZ(abstractC2274651Dts, false, new ALambdaS489S0200000_16(shortVideoContext, this, 311), 3);
                        AlsDSLKt.LIZIZ(abstractC2274651Dts, new ALambdaS489S0200000_16(shortVideoContext, abstractC2274651Dts, 323));
                    }
                };
            }
        });
        ServiceManager.get().bind(InterfaceC709090Rku.class, new ServiceProvider() { // from class: X.0Rm6
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new InterfaceC709090Rku() { // from class: X.0Rm5
                    @Override // X.InterfaceC709090Rku
                    public final Intent LIZ(Context context2, VideoPublishEditModel model, int i) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(model, "model");
                        return EditDraftIntentKtxKt.LIZ(context2, model, i, null, "[EditFastPublishService.generateIntent]");
                    }

                    @Override // X.InterfaceC709090Rku
                    public final void LIZIZ(FragmentActivity activity, Intent data, VideoPublishEditModel model) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(model, "model");
                        int intExtra = data.getIntExtra("extra.PERMISSION", 0);
                        PublishMobHelper.LJIJJLI(intExtra, model, "video_edit_page", -1, "", -1);
                        SimpleStepsPermissionViewModel simpleStepsPermissionViewModel = (SimpleStepsPermissionViewModel) C1AO0.LIZ(activity).LIZ(SimpleStepsPermissionViewModel.class);
                        EditPermissionModel editPermissionModel = model.getEditPermissionModel();
                        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
                        simpleStepsPermissionViewModel.Yk1(intExtra, model.getEditPermissionModel().getAllowRecommend(), model, C748930TJg.LIZIZ(new C745360T5n(AwemePermissionDependScene.OLD_SELECT_PRIVACY_SETTINGS, C0TDB.LJIILIIL(model).LIZ), editPermissionModel));
                    }
                };
            }
        });
        if (!z && !CommonStackTraceExp.getEnable()) {
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IEditFastPublishService  bind code:");
            sb2.append(ThreadMethodProxy.currentThread());
            C1G59.LJIIIIZZ(c530450KkS, StringBuilderCache.release(sb2), new Throwable());
        }
        ServiceManager.get().bind(C0S6X.class, new ServiceProvider() { // from class: X.0TeA
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new IMStoryServiceImpl();
            }
        });
        ServiceManager.get().bind(InterfaceC675770QVw.class, new ServiceProvider() { // from class: X.0T4A
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new InterfaceC675770QVw() { // from class: X.0T48
                    @Override // X.InterfaceC675770QVw
                    public final void LIZ(CreationData creationData, Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(creationData, "creationData");
                        InterfaceC744940T3x interfaceC744940T3xLIZ = new C0TEP(null, creationData).LIZ();
                        String enterFrom = creationData.getEditReportModel().getEnterFrom();
                        if (enterFrom.length() == 0) {
                            enterFrom = "video_edit_page";
                        }
                        PublishMob.LJJIJ(context2, interfaceC744940T3xLIZ, enterFrom, false, new ALambdaS491S0200000_18(interfaceC744940T3xLIZ, creationData, 34));
                    }
                };
            }
        });
        ServiceManager.get().bind(InterfaceC2313551FaQ.class, new ServiceProvider() { // from class: X.1FaI
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new InterfaceC2313551FaQ() { // from class: X.1FaJ
                };
            }
        });
        ServiceManager.get().bind(ICommentService.class, new ServiceProvider() { // from class: X.1FZr
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return CommentServiceImpl.LIZIZ.getValue();
            }
        });
        ServiceManager.get().bind(IChallengeService.class, new ServiceProvider() { // from class: X.1FZq
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return ChallengeServiceImpl.LIZ.getValue();
            }
        });
        ServiceManager.get().bind(IXEmojiService.class, new ServiceProvider() { // from class: X.0RKd
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new IXEmojiService() { // from class: X.0RKc
                    @Override // com.ss.android.ugc.aweme.services.external.IXEmojiService
                    public final void openPrivacyPage(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        IMProxy.get().getEmojiService().LJIIIZ(context2);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IXEmojiService
                    public final void openAIEmojiComposePage(Activity activity, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        IMProxy.get().getEmojiService().openAIEmojiComposePage(activity, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IXEmojiService
                    public final void openXmojiComposePage(Activity activity, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        IMProxy.get().getEmojiService().LJFF(activity, bundle);
                    }
                };
            }
        });
        ServiceManager.get().bind(InterfaceC680200QfP.class, new ServiceProvider() { // from class: X.0QqA
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new PoiRecordFactory();
            }
        });
        ServiceManager.get().bind(InterfaceC683440Qkd.class, new ServiceProvider() { // from class: X.0QqB
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new AIGCRecordFactory();
            }
        });
        if (CommentFeatureSettingsForPreviewEdit.LIZ()) {
            ServiceManager.get().bind(ICommentInfiniService.class, new ServiceProvider() { // from class: X.1FZs
                @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
                public final Object get() {
                    return new C501790JfK();
                }
            });
        }
        C744860T3p.LIZ.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ActivityStack.addAppBackGroundListener(new ActivityStack.OnAppBackGroundListener() { // from class: X.0TcX
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                C744860T3p.LIZJ = System.currentTimeMillis();
            }
        });
        if (!z) {
            NLECreativeExperiment nLECreativeExperiment = NLECreativeExperiment.LIZ;
            if (this.LJFF == null) {
                this.LJFF = new NLECreativeExpProviderServiceImpl();
            }
            InterfaceC2313521FaN callBack = this.LJFF.getCallBack();
            nLECreativeExperiment.getClass();
            C1257840ijD c1257840ijD3 = NLECreativeExperiment.LIZJ;
            KProperty<?>[] kPropertyArr3 = NLECreativeExperiment.LIZIZ;
            c1257840ijD3.setValue(nLECreativeExperiment, kPropertyArr3[0], callBack);
            if (this.LJFF == null) {
                this.LJFF = new NLECreativeExpProviderServiceImpl();
            }
            NLECreativeExperiment.LIZLLL.setValue(nLECreativeExperiment, kPropertyArr3[1], this.LJFF.getVEPublicCallback());
            if (this.LJFF == null) {
                this.LJFF = new NLECreativeExpProviderServiceImpl();
            }
            NLECreativeExperiment.LJ.setValue(nLECreativeExperiment, kPropertyArr3[2], this.LJFF.getAdvancedEditCallback());
            DataSessionPool dataSessionPool = DataSessionPool.LIZ;
            DataSessionPool dataSessionPool2 = DataSessionPool.LIZ;
            Context applicationContext = context.getApplicationContext();
            dataSessionPool2.getClass();
            DataSessionPool.LIZJ.setValue(dataSessionPool2, DataSessionPool.LIZIZ[0], applicationContext);
        }
        if (C01DQ.LIZ) {
            Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl.1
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
                    return 524305;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    C726150STq.LIZ(context);
                }
            });
        } else {
            C726150STq.LIZ(context);
        }
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("awe_publish_setting_config_delay_enable", "com/ss/android/ugc/aweme/experiment/PublishSettingConfigDelayExperiment", "ExpGroup2", false)) {
            Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl.2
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
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    C747940TFl.LIZIZ();
                }
            });
        } else {
            C747940TFl.LIZIZ();
        }
        AlbumKitInitializer.LIZ();
        this.LIZ.set(true);
        C0QNU.LIZ.set(true);
        if (!z) {
            channel = C765500Tth.LIZJ();
        } else {
            channel = AppContextManager.INSTANCE.getChannel();
        }
        if ((LJI() || channel.startsWith("koopa_fastbot_")) && C385001Uv.LJ("ab_repo_cold_boot").LIZ("enable_camera_audio_checker", "com/ss/android/ugc/aweme/property/EnableCameraAudioChecker", "ExpGroup2", true)) {
            C385001Uv.LJ("ab_repo_cold_boot").LIZJ(3, "camera_audio_checker_internal_time", "com/ss/android/ugc/aweme/property/CameraAudioCheckerInternalTime", "ExpGroup2");
        }
        if (AutoTestImageEffectMock.LIZ()) {
            ((IModeoInit) ServiceManager.get().getService(IModeoInit.class)).LIZJ(context);
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new AvTempLegoTask() { // from class: com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl.3
            @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final int targetProcess() {
                return 1;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                return WorkType.BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context2) {
                if (StoryOptimizeSwitch.LIZLLL()) {
                    C1FJO.LIZ = new C1FJP() { // from class: X.1FJQ
                    };
                }
                if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(2))).booleanValue()) {
                    try {
                        JobIntentService.LIZIZ(C2317371Fga.LIZ, OriginalSoundUploadService.class, 3008, new Intent());
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.pos11", "tri", "java/lang/Exception", ProfileManager.VERSION);
                        C1G59.LJIIIZ(C0GHI.LIZIZ, e2);
                    }
                }
                AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
                AnnualMemoryDataUtil.LIZJ();
            }
        });
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(1))).booleanValue()) {
            transaction.add((LegoTask) new SubscribeDownloadEventTask());
        }
        if (((Boolean) AICreationPrefetchByWsEnable.LIZ.getValue()).booleanValue()) {
            transaction.add((LegoTask) new AIGCPrefetchByWsTask());
        }
        transaction.commit();
        if (C373801Qn.LIZ() > 0) {
            ExtractFrameConfig.LIZIZ = C373801Qn.LIZ() * 1000;
        }
        C0RK8 c0rk82 = C0RK8.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("AVInitializerImpl initialize end isOpt:");
        sb3.append(z);
        C1G59.LJIILIIL(c0rk82, StringBuilderCache.release(sb3));
    }
}
