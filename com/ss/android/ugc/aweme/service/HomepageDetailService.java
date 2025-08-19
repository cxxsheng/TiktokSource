package com.ss.android.ugc.aweme.service;

import X.AbstractC21647719h2;
import X.AnonymousClass0353;
import X.C035P;
import X.C035W;
import X.C1BSU;
import X.C1BXO;
import X.C2399271IpO;
import X.C2401111IsM;
import X.C565630M0g;
import X.C8252034d;
import X.C8262034n;
import X.C8264034p;
import X.C847103Co;
import X.C984703mM;
import X.C984803mN;
import X.C998703oc;
import X.InterfaceC2209291BSa;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ug.expore.ExploreExtServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.IHomepageDetailService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.experiment.FixC2EnterFromParamsExp;
import com.ss.android.ugc.aweme.explore.ExploreExtService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.homepage.basebusiness.component.MAIMComponent;
import com.ss.android.ugc.aweme.homepage.basebusiness.component.MRIMComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment.MPFAppEnterComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment.MPFLogMessageNoticeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MALiveInnerPushComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MAMallComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MAPrintViewScreenshotComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MAPullLiveComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MAPushComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MASearchComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFPageReportComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFPushComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFBottomTabClickEventComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFDeeplinkComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFIMComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFLiveTakeBubbleComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFSettingDoneComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MABaseOptimizeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MAColdBootLoggerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MADexImageComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MAIMLandingComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MAJankComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MALandingPageCheckComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MALaunchMetricComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MAMainActivityJatoComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MAScheduleStageComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MASnapShotViewComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MAStarUpComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MAViewFactoryComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MAWarmBootComponent;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainpagefragment.MPFColdBootLoggerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFDislikeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFFeedFollowAbilityComponent;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFFeedNearbyAbilityComponent;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFLauncherPageStateComponent;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFPageReportComponent;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFPageStateObserveComponent;
import com.ss.android.ugc.aweme.homepage.tetris.task.MALegoTaskComponent;
import com.ss.android.ugc.aweme.homepage.tetris.task.MainActivityLegoPreloadTask;
import com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService;
import com.ss.android.ugc.aweme.im.sdk.landing.IMLandingService;
import com.ss.android.ugc.aweme.im.service.IExternalLandingService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.guide.shoot.MPFShootGuideComponent;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.android.ugc.aweme.notice.NoticeDYOnlyServiceImpl;
import com.ss.android.ugc.aweme.notice.api.INoticeDYOnlyService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.splash.MainRedirectUtils;
import com.ss.android.ugc.aweme.tetris.ActivityWorkComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HomepageDetailService implements IHomepageDetailService {
    public static volatile HomepageDetailService LIZ;

    public static HomepageDetailService LIZJ() {
        if (LIZ == null) {
            synchronized (HomepageDetailService.class) {
                if (LIZ == null) {
                    LIZ = new HomepageDetailService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MainActivityLegoPreloadTask LJII() {
        return new MainActivityLegoPreloadTask();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFLiveTakeBubbleComponent LJIIIIZZ() {
        return new MPFLiveTakeBubbleComponent();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.035P] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final C035P LJIIIZ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.035P
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MPFOptimizeGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MPFColdBootLoggerComponent());
                Object objX7 = C1BXN.LIZIZ.X7();
                Intrinsics.checkNotNull(objX7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tetris.BaseComponent<out androidx.lifecycle.ViewModel>");
                LIZIZ((BaseComponent) objX7);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034n] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final C8262034n LJIIJ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034n
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MALegoTaskGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MALegoTaskComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFBottomTabClickEventComponent LJIIJJI() {
        return new MPFBottomTabClickEventComponent();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFPageStateObserveComponent LJIIL() {
        return new MPFPageStateObserveComponent();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFPermissionComponent LJIILIIL() {
        return new MPFPermissionComponent();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFIMComponent LJIILL() {
        return new MPFIMComponent();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.03mM] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final C984703mM LJIIZILJ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.03mM
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MFSocialGroup";
            }

            /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                Iterator<T> it = C2264311DdC.LIZIZ.LJ().iterator();
                while (it.hasNext()) {
                    LIZIZ((BaseComponent) it.next());
                }
                Iterator<T> it2 = C2401111IsM.LIZIZ.LJJLIIIJLLLLLLLZ().iterator();
                while (it2.hasNext()) {
                    LIZIZ((BaseComponent) it2.next());
                }
                Iterator<T> it3 = C2397141Ilx.LIZIZ.LJJLIIIJLLLLLLLZ().iterator();
                while (it3.hasNext()) {
                    LIZIZ((BaseComponent) it3.next());
                }
                LegouExperimentServiceDefault.LJIJJ().LJ();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034p] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final C8264034p LJIJ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034p
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MRBaseBusinessGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MRIMComponent());
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.03mN] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final C984803mN LJIJI() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.03mN
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MPFSocialGroup";
            }

            /* JADX WARN: Type inference failed for: r0v60, types: [T, kotlin.Unit] */
            /* JADX WARN: Type inference failed for: r0v62, types: [T, kotlin.Unit] */
            /* JADX WARN: Type inference failed for: r0v65, types: [T, kotlin.Unit] */
            /* JADX WARN: Type inference failed for: r0v71, types: [T, kotlin.Unit] */
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                INoticeDYOnlyService iNoticeDYOnlyServiceLJ;
                IExternalLandingService iExternalLandingServiceLJ;
                LIZIZ(C19512111Fk.LIZIZ.getMPFProfileDotComponent());
                List<BaseComponent<ViewModel>> mPFComponents = AccountProxyService.get().getMPFComponents();
                Intrinsics.checkNotNullExpressionValue(mPFComponents, "getMPFComponents(...)");
                Iterator<T> it = mPFComponents.iterator();
                while (it.hasNext()) {
                    BaseComponent<? extends ViewModel> baseComponent = (BaseComponent) it.next();
                    Intrinsics.checkNotNull(baseComponent);
                    LIZIZ(baseComponent);
                }
                LIZIZ(C19512111Fk.LIZIZ.getMPFPreloadProfileComponent());
                DefaultHomePageFlavorService.LJIJJ().LJIJI();
                LIZIZ(PlayletTabService.LJJIJIIJI().LJII());
                if (MLVideoChannelImpl.LJJIL().LJIL()) {
                    LIZIZ(MLVideoChannelImpl.LJJIL().LJJI());
                }
                LIZIZ(FamiliarTabService.INSTANCE.getLandingService().getMPFHotLaunchEnterFamiliarComponent());
                Iterator<T> it2 = C2264311DdC.LIZIZ.LIZIZ().iterator();
                while (it2.hasNext()) {
                    LIZIZ((BaseComponent) it2.next());
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeDYOnlyService.class, false);
                if (serviceFromMap != null) {
                    iNoticeDYOnlyServiceLJ = (INoticeDYOnlyService) serviceFromMap;
                } else {
                    iNoticeDYOnlyServiceLJ = NoticeDYOnlyServiceImpl.LJ();
                }
                LIZIZ(iNoticeDYOnlyServiceLJ.LIZJ());
                LIZIZ(FamiliarTabService.INSTANCE.getLandingService().getMPFFamiliarEnterComponent());
                Iterator<T> it3 = C035A.LIZIZ.LIZ().iterator();
                while (it3.hasNext()) {
                    LIZIZ((BaseComponent) it3.next());
                }
                Iterator<T> it4 = C2397141Ilx.LIZIZ.LJJIJIL().iterator();
                while (it4.hasNext()) {
                    LIZIZ((BaseComponent) it4.next());
                }
                Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IExternalLandingService.class, false);
                if (serviceFromMap2 != null) {
                    iExternalLandingServiceLJ = (IExternalLandingService) serviceFromMap2;
                } else {
                    iExternalLandingServiceLJ = IMLandingService.LJ();
                }
                Intrinsics.checkNotNullExpressionValue(iExternalLandingServiceLJ, "getService(...)");
                LIZIZ(iExternalLandingServiceLJ.LIZJ());
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    Iterator<T> it5 = C2401111IsM.LIZIZ.LLLIIL().iterator();
                    while (it5.hasNext()) {
                        LIZIZ((BaseComponent) it5.next());
                    }
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                DefaultHomePageFlavorService.LJIJJ().LJIILL();
                Iterator<T> it6 = C2401111IsM.LIZIZ.LLLIIL().iterator();
                while (it6.hasNext()) {
                    LIZIZ((BaseComponent) it6.next());
                }
                LIZIZ(C19512111Fk.LIZIZ.getMPFProfileTabClickComponent());
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    CallResult callResult2 = callScope2.getCallResult();
                    LIZ(new MPFDislikeComponent());
                    callResult2.value = Unit.INSTANCE;
                }
                callScope2.getCallResult();
                FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
                LIZIZ(familiarTabService.getLandingService().getMPFFamiliarTabAbilityComponent());
                LIZIZ(familiarTabService.getLandingService().getMPFFamiliarTabLandingComponent());
                LIZIZ(familiarTabService.getLandingService().getMPFFamiliarTabClickComponent());
                LIZIZ(familiarTabService.getLandingService().getMPFFeedFamiliarAbilityComponent());
                C19362310iI c19362310iI = C19362310iI.LIZIZ;
                if (c19362310iI.LJIILIIL()) {
                    LIZIZ(c19362310iI.LJIIZILJ());
                }
                LIZ(new MPFFeedFollowAbilityComponent());
                CallScope callScope3 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope3.getHasMatched()) {
                    CallResult callResult3 = callScope3.getCallResult();
                    LIZ(new MPFFeedNearbyAbilityComponent());
                    callResult3.value = Unit.INSTANCE;
                }
                callScope3.getCallResult();
                CallScope callScope4 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope4.getHasMatched()) {
                    callScope4.getCallResult().value = Unit.INSTANCE;
                }
                callScope4.getCallResult();
                DefaultHomePageFlavorService.LJIJJ().LJIIIIZZ();
                LIZIZ(MLVideoChannelImpl.LJJIL().getLandingComponent());
                LIZIZ(HotSpotFeedService.LIZ().getLandingComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFDeeplinkComponent LJIJJ() {
        return new MPFDeeplinkComponent();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MFPushComponent LJIJJLI() {
        return new MFPushComponent();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFPageReportComponent LJIL() {
        return new MPFPageReportComponent();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.035W] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final C035W LJJ() {
        return new BaseComponentGroup<C847103Co>() { // from class: X.035W
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MPFBaseAbilityGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MPFAppEnterComponent());
                LIZIZ(C2399271IpO.LIZIZ.LJIIZILJ());
                LIZ(new MPFLogMessageNoticeComponent());
                Object objLIZJ = C2248551Css.LIZIZ.LIZJ();
                if (objLIZJ instanceof BaseComponent) {
                    LIZIZ((BaseComponent) objLIZJ);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final BaseComponentGroup<? extends ViewModel> LJJI() {
        return C2399271IpO.LIZIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFShootGuideComponent LJJIFFI() {
        return new MPFShootGuideComponent();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034d] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final C8252034d LJJII() {
        return new BaseComponentGroup<Object>() { // from class: X.034d
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MAOptimizeGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                if (DefaultHomePageFlavorService.LJIJJ().LIZ()) {
                    LIZ(new MASnapShotViewComponent());
                }
                LIZ(new MAMainActivityJatoComponent());
                LIZ(new ActivityWorkComponent());
                LIZ(new MALandingPageCheckComponent());
                LIZ(new MAScheduleStageComponent());
                DefaultHomePageFlavorService.LJIJJ().LJIILLIIL();
                LIZ(new MAIMLandingComponent());
                LIZ(new MAWarmBootComponent());
                LIZ(new MALaunchMetricComponent());
                LIZ(new MAViewFactoryComponent());
                LIZ(new MABaseOptimizeComponent());
                LIZ(new MAColdBootLoggerComponent());
                LIZ(new MAJankComponent());
                LIZ(new MAStarUpComponent());
                LIZ(new MainRedirectUtils.MainRedirectComponent());
                if (PadCommonServiceImpl.LIZJ().isPad()) {
                    LIZ(new MainRedirectUtils.MainPadComponent());
                }
                LIZ(new MADexImageComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFLauncherPageStateComponent LJJIII() {
        return new MPFLauncherPageStateComponent();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MFPageReportComponent LJJIIJ() {
        return new MFPageReportComponent();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final BaseComponentGroup<? extends ViewModel> LJJIIZ() {
        return C2399271IpO.LIZIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final MPFSettingDoneComponent LJJIIZI() {
        return new MPFSettingDoneComponent();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0353] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final AnonymousClass0353 LJJIJ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.0353
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MABaseBusinessGroup";
            }

            /* JADX WARN: Type inference failed for: r0v28, types: [T, kotlin.Unit] */
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                ExploreExtService exploreExtServiceLIZIZ;
                LIZ(new MAIMComponent());
                LIZIZ(ShareExtServiceImpl.LJJIJL().LIZLLL());
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ExploreExtService.class, false);
                if (serviceFromMap != null) {
                    exploreExtServiceLIZIZ = (ExploreExtService) serviceFromMap;
                } else {
                    exploreExtServiceLIZIZ = ExploreExtServiceImpl.LIZIZ();
                }
                LIZIZ(exploreExtServiceLIZIZ.LIZ());
                LIZ(new MAPushComponent());
                DefaultHomepageCommonFlavorService.LJIILIIL().LJI();
                LIZ(new MAPullLiveComponent());
                DefaultHomepageCommonFlavorService.LJIILIIL().LIZ();
                LIZ(new MALiveInnerPushComponent());
                LIZ(new MAPrintViewScreenshotComponent());
                BaseComponent<ViewModel> mABannedComponent = AccountProxyService.get().getMABannedComponent();
                Intrinsics.checkNotNullExpressionValue(mABannedComponent, "getMABannedComponent(...)");
                LIZIZ(mABannedComponent);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                DefaultHomepageCommonFlavorService.LJIILIIL().LJIIIZ();
                LIZ(new MASearchComponent());
                DefaultHomepageCommonFlavorService.LJIILIIL().LJIIJ();
                LIZIZ(C2399271IpO.LIZIZ.LJIILJJIL());
                if (DefaultHomepageCommonFlavorService.LJIILIIL().LJIIIIZZ()) {
                    BaseComponent<ViewModel> mAGrayComponent = MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMAGrayComponent();
                    Intrinsics.checkNotNullExpressionValue(mAGrayComponent, "getMAGrayComponent(...)");
                    LIZIZ(mAGrayComponent);
                }
                DefaultHomepageCommonFlavorService.LJIILIIL().LIZIZ();
                LIZ(new MAMallComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final BaseComponentGroup<? extends ViewModel> LIZIZ() {
        return ToolsExternalBusinessServiceImpl.LJJJJZI().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final BaseComponentGroup<? extends ViewModel> LIZLLL() {
        return ToolsExternalBusinessServiceImpl.LJJJJZI().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final BaseComponentGroup<? extends ViewModel> LJFF() {
        return ToolsExternalBusinessServiceImpl.LJJJJZI().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final boolean LJIILJJIL() {
        if (!C2401111IsM.LIZIZ.LLILZ() && !C998703oc.LIZIZ) {
            return false;
        }
        return true;
    }

    public static IHomepageDetailService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageDetailService.class, false);
        if (serviceFromMap != null) {
            return (IHomepageDetailService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final boolean LJJIJIIJI(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return false;
        }
        return DialogShowingManager.Companion.getInstance(fragmentActivity).isSwipeUpGuideShowing(true);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final String LJI(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return "";
        }
        return LJIILLIIL(fragmentActivity, TabChangeServiceImpl.LIZJ().LIZ(fragmentActivity).sc());
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final String LJJIIJZLJL(FragmentActivity fragmentActivity) {
        if (!(fragmentActivity instanceof IMainActivity)) {
            return "";
        }
        if (MainActivityTabServiceImpl.LJI().LIZIZ(fragmentActivity)) {
            return "homepage_friends";
        }
        if (MainActivityTabServiceImpl.LJI().U(fragmentActivity)) {
            return "homepage_message";
        }
        if (MainActivityTabServiceImpl.LJI().LIZ(fragmentActivity)) {
            return "personal_homepage";
        }
        return "homepage_hot";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.api.IHomepageDetailService
    public final String LJIILLIIL(FragmentActivity fragmentActivity, String str) {
        boolean zZ70;
        boolean zF80;
        boolean zFk1;
        boolean zTd1;
        boolean zJu0;
        boolean zWu0;
        C1BSU c1bsu;
        String enterFrom;
        C1BXO c1bxo;
        String enterFrom2;
        String strCurrentSelectTab;
        String strCurrentShowTab;
        String strCurrentShowTab2;
        String strCurrentShowTab3;
        String strCurrentShowTab4;
        if (fragmentActivity != null && str != null) {
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (iMFPageAbility != null) {
                zZ70 = iMFPageAbility.z70();
                zF80 = iMFPageAbility.F80();
                zFk1 = iMFPageAbility.Fk1();
                zTd1 = iMFPageAbility.Td1();
                zJu0 = iMFPageAbility.ju0();
                zWu0 = iMFPageAbility.wu0();
            } else {
                zZ70 = false;
                zF80 = false;
                zFk1 = false;
                zTd1 = false;
                zJu0 = false;
                zWu0 = false;
            }
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            String strCurrentShowTab5 = null;
            switch (str.hashCode()) {
                case -1996153217:
                    if (str.equals("NEARBY")) {
                        return "homepage_fresh";
                    }
                    break;
                case -1382453013:
                    if (str.equals("NOTIFICATION")) {
                        return "message";
                    }
                    break;
                case -185686991:
                    if (str.equals("DUOSHAN_DISCOVERY")) {
                        ActivityResultCaller activityResultCallerYk1 = abstractC21647719h2LIZ.Yk1();
                        if ((activityResultCallerYk1 instanceof C1BSU) && (c1bsu = (C1BSU) activityResultCallerYk1) != null && (enterFrom = c1bsu.getEnterFrom()) != null) {
                            return enterFrom;
                        }
                        return "homepage_discovery";
                    }
                    break;
                case 2223327:
                    if (str.equals("HOME")) {
                        if (abstractC21647719h2LIZ.Yk1() instanceof InterfaceC2209291BSa) {
                            if (iMFPageAbility != null && iMFPageAbility.G01()) {
                                return "homepage_follow";
                            }
                            if (!FamiliarTabService.INSTANCE.baseService().LLILL()) {
                                if (iMFPageAbility != null) {
                                    if (!iMFPageAbility.Nx0()) {
                                        if (iMFPageAbility != null && iMFPageAbility.zS()) {
                                            return "homepage_more";
                                        }
                                    } else {
                                        return "homepage_ecom";
                                    }
                                }
                                if (topTabAbility != null) {
                                    strCurrentSelectTab = topTabAbility.currentSelectTab(true);
                                } else {
                                    strCurrentSelectTab = null;
                                }
                                if (Intrinsics.areEqual("homepage_hangout", strCurrentSelectTab)) {
                                    return "homepage_hangout";
                                }
                                if (iMFPageAbility != null) {
                                    if (iMFPageAbility.W70()) {
                                        return "homepage_ecom_merge";
                                    }
                                    if (iMFPageAbility != null) {
                                        if (iMFPageAbility.gV()) {
                                            return "homepage_novel_lite";
                                        }
                                        if (iMFPageAbility != null && iMFPageAbility.vu0()) {
                                            return "homepage_xlive";
                                        }
                                    }
                                }
                                if (!zZ70) {
                                    if (zF80) {
                                        return "homepage_life";
                                    }
                                    if (zFk1) {
                                        return "homepage_trending";
                                    }
                                    if (!zTd1) {
                                        if (zJu0) {
                                            return "homepage_tablive";
                                        }
                                        if (topTabAbility != null) {
                                            strCurrentShowTab = topTabAbility.currentShowTab(true);
                                        } else {
                                            strCurrentShowTab = null;
                                        }
                                        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_pad_game")) {
                                            return "homepage_pad_game";
                                        }
                                        if (topTabAbility != null) {
                                            strCurrentShowTab2 = topTabAbility.currentShowTab(true);
                                        } else {
                                            strCurrentShowTab2 = null;
                                        }
                                        if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_pad_kids_v2")) {
                                            return "homepage_pad_kids";
                                        }
                                        if (topTabAbility != null) {
                                            strCurrentShowTab3 = topTabAbility.currentShowTab(true);
                                        } else {
                                            strCurrentShowTab3 = null;
                                        }
                                        if (Intrinsics.areEqual(strCurrentShowTab3, "homepage_playlet_stream")) {
                                            return "homepage_playlet_stream";
                                        }
                                        if (topTabAbility != null) {
                                            strCurrentShowTab4 = topTabAbility.currentShowTab(true);
                                        } else {
                                            strCurrentShowTab4 = null;
                                        }
                                        if (Intrinsics.areEqual(strCurrentShowTab4, "homepage_mediumvideo_feed")) {
                                            return "homepage_mediumvideo_feed";
                                        }
                                        if (zWu0) {
                                            return "homepage_video_hotsoon";
                                        }
                                        if (topTabAbility != null) {
                                            strCurrentShowTab5 = topTabAbility.currentShowTab(true);
                                        }
                                        if (Intrinsics.areEqual("homepage_square", strCurrentShowTab5) && ((Boolean) FixC2EnterFromParamsExp.LIZ.getValue()).booleanValue()) {
                                            return "homepage_square";
                                        }
                                        return "homepage_hot";
                                    }
                                    return "homepage_learn";
                                }
                                return "homepage_fresh";
                            }
                            return "homepage_familiar";
                        }
                        int iIl1 = abstractC21647719h2LIZ.il1(abstractC21647719h2LIZ.al1());
                        if (iIl1 == 1) {
                            return "homepage_follow";
                        }
                        if (iIl1 != 7) {
                            if (iIl1 != 31) {
                                if (iIl1 != 36) {
                                    return "homepage_hot";
                                }
                                return "homepage_ecom";
                            }
                            return "homepage_learn";
                        }
                        return "homepage_fresh";
                    }
                    break;
                case 2358804:
                    if (str.equals("MALL")) {
                        return "homepage_ecom";
                    }
                    break;
                case 2614219:
                    if (str.equals("USER")) {
                        return "personal_homepage";
                    }
                    break;
                case 117888373:
                    if (str.equals("FRIENDS")) {
                        return "homepage_friends";
                    }
                    break;
                case 1496902551:
                    if (str.equals("SHOPPING_CART")) {
                        return "homepage_cart";
                    }
                    break;
                case 1570034309:
                    if (str.equals("FAMILIAR")) {
                        ActivityResultCaller activityResultCallerYk12 = abstractC21647719h2LIZ.Yk1();
                        if ((activityResultCallerYk12 instanceof C1BXO) && (c1bxo = (C1BXO) activityResultCallerYk12) != null && (enterFrom2 = c1bxo.getEnterFrom()) != null) {
                            return enterFrom2;
                        }
                        return "homepage_familiar";
                    }
                    break;
                case 2079338417:
                    if (str.equals("FOLLOW")) {
                        return "homepage_follow";
                    }
                    break;
                case 2141830214:
                    if (str.equals("HUBBLE")) {
                        return "homepage_search_home";
                    }
                    break;
            }
        }
        return "";
    }
}
