package com.ss.android.ugc.aweme.service;

import X.AbstractC675602db;
import X.AnonymousClass0352;
import X.C0M1D;
import X.C1094770eUC;
import X.C11F6;
import X.C11F7;
import X.C1256170igW;
import X.C1297940jlt;
import X.C12GR;
import X.C1307640k1X;
import X.C1339610kr6;
import X.C1339620kr7;
import X.C19270310Kk;
import X.C1D5G;
import X.C2250271Cve;
import X.C2250291Cvg;
import X.C2399271IpO;
import X.C783820Ui9;
import X.C8253034e;
import X.C8254034f;
import X.C858760Xfj;
import X.C985003mP;
import X.InterfaceC1271790j5i;
import X.InterfaceC19820012Zv;
import X.InterfaceC19822512aK;
import X.InterfaceC320650Caq;
import Y.ADListenerS712S0100000_28;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.drawable.DoubleColorBallAnimationViewOld;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.Obey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IMicroAppService;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkSwitchComponent;
import com.ss.android.ugc.aweme.dux.DoubleColorInitConfigServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.popview.AntiAddictionPopViewTrigger;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MABroadcastComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MACommonAbilityComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MADataCenterComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAEventBusComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAFinishComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAKeyDownComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAKeyLongPressComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAKeyUpComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAMainTabLandingComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MANightClearViewCachesComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAPausePanelComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAPlayerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MASdCardComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAStateManagerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAThemeAdaptComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot.MRMainTabClickComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot.MRMainTabLandingComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot.MRNightModeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot.MRStateManagerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAAwemeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MADixintongMobComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAFirstLaunchComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAFloatWindowAdaptationComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAOpenPlatformCompoent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAPreinstallComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAPrivacyDialogMonitorComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAScreenShootComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAVenusComponent;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.miniapp_business.impl.MicroAppServiceImpl;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendScene;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendStrategy;
import com.ss.android.ugc.aweme.recall.v2.RecallPersonalRecommendV2Dialog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HomepageCommonService implements IHomepageService {
    public static volatile HomepageCommonService LIZIZ;
    public boolean LIZ;

    public static HomepageCommonService LJJJJJ() {
        if (LIZIZ == null) {
            synchronized (HomepageCommonService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HomepageCommonService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJIJJ() {
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJIJL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJJI() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LIZ() {
        return C2250271Cve.LIZIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final int LIZIZ() {
        return C2250271Cve.LIZIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LIZJ() {
        return C2250271Cve.LIZIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final InterfaceC19822512aK LIZLLL() {
        return C2250271Cve.LIZIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJ() {
        return C2250271Cve.LIZIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final C12GR LJFF() {
        return C2250271Cve.LIZIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final InterfaceC1271790j5i LJI() {
        return C2250271Cve.LIZIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final InterfaceC320650Caq LJIIIIZZ() {
        return C2250271Cve.LIZIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJIIJ() {
        return C2250271Cve.LIZIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final InterfaceC19822512aK LJIIL() {
        return C2250271Cve.LIZIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJIILIIL() {
        return C2250271Cve.LIZIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final InterfaceC1271790j5i LJIILLIIL() {
        return C2250271Cve.LIZIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJIIZILJ() {
        return C2250271Cve.LIZIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJIJ() {
        return C2250271Cve.LIZIZ.LJIJ();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034f] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final C8254034f LJJIII() {
        return new BaseComponentGroup<C783820Ui9>() { // from class: X.034f
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MRBaseAbilityGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MRStateManagerComponent());
                LIZIZ(C2399271IpO.LIZIZ.LJIILIIL());
                LIZ(new MRMainTabClickComponent());
                LIZ(new MRNightModeComponent());
                LIZ(new MRMainTabLandingComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJJIIJZLJL() {
        return C2399271IpO.LIZIZ.LJIIJJI();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0352] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final AnonymousClass0352 LJJIJ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.0352
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MAPlatformBusinessGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                IMicroAppService iMicroAppServiceLIZJ;
                List<BaseComponent<ViewModel>> listLIZ;
                LIZ(new MAOpenPlatformCompoent());
                LIZ(new MAVenusComponent());
                DefaultHomepageCommonFlavorService.LJIILIIL().LIZJ();
                LIZ(new MAPreinstallComponent());
                LIZ(new MAAwemeComponent());
                LIZ(new MADixintongMobComponent());
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMicroAppService.class, false);
                if (serviceFromMap != null) {
                    iMicroAppServiceLIZJ = (IMicroAppService) serviceFromMap;
                } else {
                    iMicroAppServiceLIZJ = MicroAppServiceImpl.LIZJ();
                }
                if (iMicroAppServiceLIZJ != null && (listLIZ = iMicroAppServiceLIZJ.LIZ()) != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        LIZIZ((BaseComponent) it.next());
                    }
                }
                LIZ(new MAFloatWindowAdaptationComponent());
                LIZ(new MAFirstLaunchComponent());
                LIZ(new MAPrivacyDialogMonitorComponent());
                LIZ(new MAScreenShootComponent());
                C2399271IpO c2399271IpO = C2399271IpO.LIZIZ;
                LIZIZ(c2399271IpO.LJFF());
                LIZIZ(c2399271IpO.LJ());
                BaseComponent<? extends ViewModel> mAHotSwitchComponent = LargeFontModeService.LIZ().getMAHotSwitchComponent();
                if (mAHotSwitchComponent != null) {
                    LIZ(mAHotSwitchComponent);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJJIJIIJI() {
        return ScreenInBurnStrategyV6Experiment.LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.03mP] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final C985003mP LJJIJIIJIL() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.03mP
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MASocialGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                Iterator<T> it = C984903mO.LIZIZ.LIZIZ().iterator();
                while (it.hasNext()) {
                    LIZIZ((BaseComponent) it.next());
                }
                DefaultHomepageCommonFlavorService.LJIILIIL().LIZLLL();
                LIZIZ(C2401111IsM.LIZIZ.LJLJI());
                Iterator<T> it2 = C2264311DdC.LIZIZ.LIZJ().iterator();
                while (it2.hasNext()) {
                    LIZIZ((BaseComponent) it2.next());
                }
                Iterator<T> it3 = C19512111Fk.LIZIZ.getProfileComponents().iterator();
                while (it3.hasNext()) {
                    LIZIZ((BaseComponent) it3.next());
                }
                LIZIZ(C985103mQ.LIZ.LJFF());
                LIZIZ(C984903mO.LIZIZ.LIZ());
                CommentService.LIZ.getClass();
                LIZIZ(CommentServiceImpl.LLLL().LLIIJI());
                CommentWatermarkSwitchComponent commentWatermarkSwitchComponentLJLJJL = CommentServiceImpl.LLLL().LJLJJL();
                if (commentWatermarkSwitchComponentLJLJJL != null) {
                    LIZ(commentWatermarkSwitchComponentLJLJJL);
                }
                LIZIZ(C035B.LIZIZ.LIZ());
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034e] */
    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final C8253034e LJJJI() {
        return new BaseComponentGroup<C783820Ui9>() { // from class: X.034e
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MABaseAbilityGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MAStateManagerComponent());
                LIZ(new MANightClearViewCachesComponent());
                LIZ(new MAPlayerComponent());
                LIZ(new MABroadcastComponent());
                LIZ(new MACommonAbilityComponent());
                LIZ(new MAEventBusComponent());
                LIZ(new MASdCardComponent());
                LIZ(new MAMainTabLandingComponent());
                LIZ(new MAPausePanelComponent());
                LIZ(new MADataCenterComponent());
                LIZ(new MAKeyDownComponent());
                LIZIZ(C2399271IpO.LIZIZ.LJIJ());
                LIZ(new MAKeyUpComponent());
                LIZ(new MAKeyLongPressComponent());
                LIZ(new MAFinishComponent());
                LIZ(new MAThemeAdaptComponent());
                HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJIILL();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final InterfaceC19820012Zv LJJIIZ() {
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            return mPFHomeTabBubbleAbility.ST();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJJJIZL() {
        RecallPersonalRecommendStrategy.LIZIZ().storeLong("turnoff_personal_recommend", System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void openGuestMode() {
        EventBusWrapper.post(new Object() { // from class: X.1Cvf
        });
        HashMap<String, ArrayList<AbstractC675602db>> map = Obey.LIZ;
        Obey.LIZIZ(C1094770eUC.LIZIZ);
    }

    public static IHomepageService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageService.class, false);
        if (serviceFromMap != null) {
            return (IHomepageService) serviceFromMap;
        }
        return LJJJJJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJJIIZI() {
        int intValue = ABManager.getInstance().getIntValue(true, "pad_social_ug_optimization", 31744, 0);
        if (intValue == 2 || intValue == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final String LJJIJLIJ() {
        String str = C1339610kr6.LIZIZ;
        C1339610kr6 c1339610kr6LIZ = C1339620kr7.LIZ();
        c1339610kr6LIZ.getClass();
        String string = c1339610kr6LIZ.LIZ.getString("impr_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final String[] V() {
        String str = C1339610kr6.LIZIZ;
        C1339610kr6 c1339610kr6LIZ = C1339620kr7.LIZ();
        c1339610kr6LIZ.getClass();
        String[] stringArray = c1339610kr6LIZ.LIZ.getStringArray("rec_emojis", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJIJJLI() {
        if ((!PopViewManager.LJI(EnterHomeTrigger.LIZ).isEmpty()) || (!PopViewManager.LJI(AppForegroundTrigger.LIZ).isEmpty()) || (!PopViewManager.LJI(AntiAddictionPopViewTrigger.LIZ).isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJJ() {
        IABTestService iABTestServiceAbTestService;
        IExternalService orDefault$default;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orDefault$default2 = IExternalService.Companion.getOrDefault$default(companion, null, 1, null);
        if (orDefault$default2 != null && (iABTestServiceAbTestService = orDefault$default2.abTestService()) != null && iABTestServiceAbTestService.enableVideoRecordFragment() && (orDefault$default = IExternalService.Companion.getOrDefault$default(companion, null, 1, null)) != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null && iRecordPageFragmentServiceRecordPageFragmentService.isVideoRecordFragmentVisible()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final LiveData<Boolean> videoRecordFragmentState() {
        IExternalService orNull;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        IABTestService iABTestServiceAbTestService;
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orNull2 = companion.getOrNull();
        boolean z = false;
        if (orNull2 != null && (iABTestServiceAbTestService = orNull2.abTestService()) != null && iABTestServiceAbTestService.enableVideoRecordFragment()) {
            z = true;
        }
        if (!z || (orNull = companion.getOrNull()) == null || (iRecordPageFragmentServiceRecordPageFragmentService = orNull.recordPageFragmentService()) == null) {
            return null;
        }
        return iRecordPageFragmentServiceRecordPageFragmentService.videoRecordFragmentState();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJIJI(boolean z) {
        this.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJIILJJIL(C1307640k1X listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2250271Cve.LIZIZ.LJIILJJIL(listener);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean LJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1297940jlt.LIZ(activity).b;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final String LJJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C0M1D.LIZ(activity).sc();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJJ(boolean z) {
        C11F6.a.getClass();
        C11F7.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1297940jlt.LIZ(activity).a = false;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final boolean isHomeDialogTriggerEnable(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1297940jlt.LIZ(activity).a;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJIFFI(boolean z) {
        if (z != RecallPersonalRecommendStrategy.LIZIZ().getBoolean("personal_recommend_status", z)) {
            RecallPersonalRecommendStrategy.LIZIZ().clear();
        } else {
            RecallPersonalRecommendStrategy.LIZIZ().storeBoolean("personal_recommend_status", z);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJJJI(FragmentActivity fragmentActivity) {
        C858760Xfj c858760XfjLIZIZ = MainPageServiceImpl.LIZJ().LIZIZ(fragmentActivity);
        if (c858760XfjLIZIZ != null) {
            c858760XfjLIZIZ.LJJIJIIJI(C19270310Kk.LIZIZ.LJJIIJ().LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJIZ(Function0<Unit> dismissListener) {
        String str;
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        C2250291Cvg c2250291Cvg = new Object() { // from class: X.1Cvg
        };
        RecallPersonalRecommendScene scene = RecallPersonalRecommendScene.HOME_NEARBY_DIALOG;
        c2250291Cvg.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == RecallPersonalRecommendScene.HOME_RECOMMEND_DIALOG) {
            str = "homepage_hot";
        } else {
            str = "homepage_fresh";
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            RecallPersonalRecommendV2Dialog recallPersonalRecommendV2Dialog = new RecallPersonalRecommendV2Dialog(currentActivity, str, scene);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(recallPersonalRecommendV2Dialog, new ADListenerS712S0100000_28(dismissListener, 19));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(recallPersonalRecommendV2Dialog);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJIJIL(boolean z) {
        boolean zLJFF = new DoubleColorInitConfigServiceImpl().LJFF();
        if (!z) {
            DoubleColorBallAnimationView.setUseNewAnimation(Boolean.valueOf(zLJFF));
            if (zLJFF) {
                DoubleColorBallAnimationView.setSupportSceneList(new DoubleColorInitConfigServiceImpl().LIZ());
            }
            long jLIZLLL = new DoubleColorInitConfigServiceImpl().LIZLLL();
            new DoubleColorInitConfigServiceImpl();
            boolean zLIZ = C1256170igW.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("useNewBall = ");
            sb.append(zLJFF);
            sb.append(", oldDelayTime = ");
            sb.append(jLIZLLL);
            sb.append(", isOpenInvalidDelayExp =");
            sb.append(zLIZ);
            ALog.i("LoadingOptInitiator", StringBuilderCache.release(sb));
            DoubleColorBallAnimationViewOld.setExpDelayTime(jLIZLLL);
            DoubleColorBallAnimationViewOld.setIsOpenInvalidateDelayExp(zLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final Drawable LJIILL(int i, HashMap<String, Bitmap> map) {
        return C2250271Cve.LIZIZ.LJIILL(i, map);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJJIIJ(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1297940jlt.LIZ(activity).b = z;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJIIIZ(String componentId, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        C2250271Cve.LIZIZ.LJIIIZ(componentId, z, function1);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageService
    public final void LJIIJJI(int i, String componentId, Function1 function1) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        C2250271Cve.LIZIZ.LJIIJJI(i, componentId, function1);
    }
}
