package com.ss.android.ugc.aweme.main.uiApiImpl;

import X.C0UW4;
import X.C1007600cDb;
import X.C1027220cjF;
import X.C1112070ew6;
import X.C14HE;
import X.C14YO;
import X.C19512111Fk;
import X.C1AI0;
import X.C1B2O;
import X.C1BKR;
import X.C1BQX;
import X.C1BS6;
import X.C1BTA;
import X.C20234413zf;
import X.C21635519f4;
import X.C2208361BOl;
import X.C2208461BOv;
import X.C2208711BPu;
import X.C2209211BRs;
import X.C2209381BSj;
import X.C2397141Ilx;
import X.C2401111IsM;
import X.C770002sp;
import X.C790970Utg;
import X.C8223033a;
import X.C852290XOu;
import X.C858730Xfg;
import X.C920003bv;
import X.InterfaceC1020910cZ4;
import X.InterfaceC858720Xff;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_impl.service.NovelHomepageServiceDefault;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.api.MultipleContentServiceDefaultImpl;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.homepage.api.constant.Quadruple;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.homepage.experiment.HomeLeftSlideExp;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataAdapterForMainFragment;
import com.ss.android.ugc.aweme.homepage.tetris.ComponentsLoggerIntercepter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.main.MainPageFragment;
import com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.praise.PraiseDialogSpi;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.specact.feedtab.FeedTabUgServiceImpl;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.theater.TheaterPageConfig;
import java.util.Collection;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class HomePageUIFrameServiceImpl extends HomePageUIFrameServiceCommonImpl {
    public static volatile HomePageUIFrameServiceImpl singletonServiceImplInstanceOfSPI;
    public final String KEY_IS_START_MAIN_ACTIVITY = "key_is_start_main_activity";

    public static HomePageUIFrameServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (HomePageUIFrameServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new HomePageUIFrameServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public C0UW4<State> getComponentLogger() {
        return ComponentsLoggerIntercepter.LIZ;
    }

    public final String getKEY_IS_START_MAIN_ACTIVITY() {
        return this.KEY_IS_START_MAIN_ACTIVITY;
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public boolean getEdgeLeftSlideGuideEnable() {
        return HomeLeftSlideExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public Class<?> getMainRootFragmentClass() {
        return C770002sp.LIZIZ.getMainRootFragmentClass();
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public Class<? extends Activity> getHomePageInflateActivityClass() {
        return MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public int getFullGuideTriggerPlayProgress() {
        C8223033a c8223033aLIZIZ;
        C1112070ew6 c1112070ew6 = (C1112070ew6) HomeLeftSlideExp.LIZ.getValue();
        if (c1112070ew6 != null && (c8223033aLIZIZ = c1112070ew6.LIZIZ()) != null) {
            return c8223033aLIZIZ.LIZIZ();
        }
        return 70;
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public boolean isFullGuideMigratePizza() {
        C1112070ew6 c1112070ew6 = (C1112070ew6) HomeLeftSlideExp.LIZ.getValue();
        if (c1112070ew6 != null && c1112070ew6.LIZIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public Quadruple<String[], int[], String[], String[]> getContentForMainFragment() {
        Quadruple quadruple = (Quadruple) C14YO.LIZ.LIZIZ(HomeTabDataAdapterForMainFragment.class);
        return new Quadruple<>(((Collection) quadruple.getFirst()).toArray(new String[0]), CollectionsKt___CollectionsKt.toIntArray((Collection) quadruple.getSecond()), ((Collection) quadruple.getThird()).toArray(new String[0]), ((Collection) quadruple.getForth()).toArray(new String[0]));
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public C858730Xfg getBuilderForFragmentInHomePageActivity() {
        C858730Xfg c858730Xfg = new C858730Xfg();
        if (HomeSideBarServiceProxy.INSTANCE.enableLeftSideBar()) {
            C1BQX.LIZIZ.LIZLLL("HomePageUIFrameService", "build home sidebar frag");
            IPadCommonServiceDelegate.INSTANCE.LJJIJIIJI(new ALambdaS851S0100000_20(c858730Xfg, 501), new ALambdaS851S0100000_20(c858730Xfg, 502));
            c858730Xfg.LIZ(null, "page_feed", MainPageFragment.class);
            c858730Xfg.LIZIZ(C19512111Fk.LIZIZ.getProfilePageClass(), "page_profile", 2, 1.0f, null);
            C21635519f4 c21635519f4 = C21635519f4.LIZIZ;
            Class<? extends CommonPageFragment> clsLIZIZ = c21635519f4.LIZIZ();
            float fLIZ = c21635519f4.LIZ();
            Bundle bundle = new Bundle();
            bundle.putBoolean("use_fixed_width", true);
            bundle.putInt("fixed_width_dp", C852290XOu.LIZIZ.LJ());
            c858730Xfg.LIZIZ(clsLIZIZ, "page_setting", 2, fLIZ, bundle);
        } else {
            c858730Xfg.LIZ(null, "page_feed", MainPageFragment.class);
            c858730Xfg.LIZIZ(C19512111Fk.LIZIZ.getProfilePageClass(), "page_profile", 1, 1.0f, null);
            C21635519f4 c21635519f42 = C21635519f4.LIZIZ;
            Class<? extends CommonPageFragment> clsLIZIZ2 = c21635519f42.LIZIZ();
            float fLIZ2 = c21635519f42.LIZ();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("use_fixed_width", true);
            bundle2.putInt("fixed_width_dp", C852290XOu.LIZIZ.LJ());
            c858730Xfg = c858730Xfg;
            c858730Xfg.LIZIZ(clsLIZIZ2, "page_setting", 1, fLIZ2, bundle2);
        }
        c858730Xfg.LIZJ = new InterfaceC858720Xff() { // from class: X.0Xfe
            @Override // X.InterfaceC858720Xff
            public final C858780Xfl LIZ(FragmentManager fragmentManager, int i) {
                return new C858780Xfl(fragmentManager, i);
            }
        };
        return c858730Xfg;
    }

    public static HomePageUIFrameService createHomePageUIFrameServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(HomePageUIFrameService.class, z);
        if (serviceFromMap != null) {
            return (HomePageUIFrameService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public int getEdgeLeftSlideWidth(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return HomeLeftSlideExp.LIZIZ(tabId);
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public boolean isSlideToProfileEnable(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (HomeLeftSlideExp.LIZIZ(tabId) > 0) {
            return true;
        }
        return false;
    }

    private final String getSecondTabDescByStoryAB(Context context) throws Resources.NotFoundException {
        String string = context.getResources().getString(R.string.__res_0x7f11334f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public void afterTabChangedInMainPageFragment(String str) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && !TextUtils.equals("HOME", str)) {
            PraiseDialogSpi.LIZIZ().LIZ(currentActivity);
        }
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public Intent getMainActivityIntent(Context context) {
        Intent intent = new Intent();
        Intrinsics.checkNotNull(context);
        intent.setClass(context, MainServiceImpl.createIMainServicebyMonsterPlugin(false).getSplashActivityClass());
        intent.setFlags(335544320);
        intent.putExtra(this.KEY_IS_START_MAIN_ACTIVITY, true);
        return intent;
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl
    public Triple<String[], int[], String[]> getContentForMainFragment(Context context) {
        Quadruple quadruple = (Quadruple) C14YO.LIZ.LIZIZ(HomeTabDataAdapterForMainFragment.class);
        Object[] array = ((Collection) quadruple.getFirst()).toArray(new String[0]);
        int[] intArray = CollectionsKt___CollectionsKt.toIntArray((Collection) quadruple.getSecond());
        Triple<String[], int[], String[]> triple = new Triple<>(array, intArray, ((Collection) quadruple.getThird()).toArray(new String[0]));
        BaseMainPageExperimentHelper.LIZ = intArray;
        return triple;
    }

    private final Bundle getMainFragmentBundle(Intent intent) {
        int intExtra;
        String stringExtra = intent.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB");
        if (TextUtils.equals(stringExtra, "FOLLOW")) {
            intExtra = C1BTA.LIZIZ.getTabPosition("homepage_follow");
        } else if (TextUtils.equals(stringExtra, "FAMILIAR") && BaseMainPageExperimentHelper.LIZ()) {
            intExtra = C1BTA.LIZIZ.getTabPosition("homepage_familiar");
        } else {
            String stringExtra2 = intent.getStringExtra("tab");
            if (StringUtils.isEmpty(stringExtra2)) {
                intExtra = intent.getIntExtra("tab", -1);
            } else {
                try {
                    intExtra = Integer.parseInt(stringExtra2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.uia.hom28", "gmaifrbun", "java/lang/Throwable", ProfileManager.VERSION);
                    intExtra = -1;
                }
            }
        }
        if (intExtra < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("tab", intExtra);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public void buildTetrisNodeInHomePage(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(activity).g;
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        if (homeSideBarServiceProxy.enableLeftSideBar()) {
            c2209381BSj.LIZIZ(0, "page_root", homeSideBarServiceProxy.getSideBarPageName(), true, false);
            c2209381BSj.LIZIZ(1, "page_root", "page_feed", true, true);
            c2209381BSj.LIZIZ(2, "page_root", "page_profile", true, false);
            c2209381BSj.LIZIZ(2, "page_root", "page_setting", false, false);
            return;
        }
        c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
        c2209381BSj.LIZIZ(1, "page_root", "page_profile", true, false);
        c2209381BSj.LIZIZ(1, "page_root", "page_setting", false, false);
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public String getSecondTabDesc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1007600cDb.LJFF() == 3) {
            return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11334e);
        }
        if (C1007600cDb.LJFF() == 1) {
            return C2401111IsM.LIZIZ.LLLLLLIL();
        }
        if (C1007600cDb.LJFF() == 11) {
            return "朋友";
        }
        if (C1007600cDb.LJFF() == 12) {
            return "商城";
        }
        return getSecondTabDescByStoryAB(context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d A[RETURN] */
    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Class<?> getItemForMainPageFragment(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.hashCode()
            r1 = 0
            switch(r0) {
                case -1417043776: goto Lb8;
                case -1289597002: goto L9d;
                case -1271119582: goto L8e;
                case -1090619219: goto L7a;
                case -1051643920: goto L6b;
                case -376425896: goto L5c;
                case -49923488: goto L4d;
                case 356388102: goto L3c;
                case 910467728: goto L31;
                case 910603205: goto L20;
                case 1491203484: goto Le;
                default: goto Ld;
            }
        Ld:
            return r1
        Le:
            java.lang.String r0 = "homepage_notification"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            r0 = 0
            com.ss.android.ugc.aweme.im.service.IIMCoreService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService.createIIMCoreServicebyMonsterPlugin(r0)
            java.lang.Class r1 = r0.getMessageFragmentClz()
            return r1
        L20:
            java.lang.String r0 = "homepage_mall"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
            java.lang.Class r1 = r0.getBottomMallFragmentClazz()
            return r1
        L31:
            java.lang.String r0 = "homepage_home"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            java.lang.Class<com.ss.android.ugc.aweme.main.MainFragment> r1 = com.ss.android.ugc.aweme.main.MainFragment.class
            return r1
        L3c:
            java.lang.String r0 = "homepage_shopping_cart"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
            java.lang.Class r1 = r0.getBottomCartFragmentClazz()
            return r1
        L4d:
            java.lang.String r0 = "homepage_duoshan_discovery"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            X.13ve r0 = X.C20209513ve.LIZIZ
            java.lang.Class r1 = r0.LIZIZ()
            return r1
        L5c:
            java.lang.String r0 = "homepage_profile"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            X.11Fk r0 = X.C19512111Fk.LIZIZ
            java.lang.Class r1 = r0.addProfileTabInMain()
            return r1
        L6b:
            java.lang.String r0 = "homepage_nearby"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            X.1IsM r0 = X.C2401111IsM.LIZIZ
            java.lang.Class r1 = r0.LJI()
            return r1
        L7a:
            java.lang.String r0 = "homepage_legou_task_page"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService$Companion r0 = com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService.Companion
            com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService r0 = r0.get()
            if (r0 == 0) goto Ld
            r0.LIZIZ()
            return r1
        L8e:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            X.1Ilx r0 = X.C2397141Ilx.LIZIZ
            java.lang.Class r1 = r0.LIZIZ()
            return r1
        L9d:
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isInTeenagerModeNewVersion()
            if (r0 == 0) goto Lc9
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            java.lang.Class r1 = r0.getTeenFamiliarFragmentClzForMPF()
            return r1
        Lb8:
            java.lang.String r0 = "homepage_theater"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService r0 = com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl.LJJI()
            java.lang.Class r1 = r0.LJI()
            return r1
        Lc9:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.familiar.exp.FamiliarTabFragmentDowngrade.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Le2
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService r0 = r0.baseService()
            java.lang.Class r1 = r0.LLILLL()
            return r1
        Le2:
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService r0 = r0.baseService()
            java.lang.Class r1 = r0.LLIIZ()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl.getItemForMainPageFragment(java.lang.String):java.lang.Class");
    }

    private final Bundle getBundleByTabId(String str, Intent intent) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1417043776:
                if (!str.equals("homepage_theater")) {
                    return null;
                }
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                extras.putSerializable("theater_page_config", new TheaterPageConfig(true, false, false, true));
                return extras;
            case -1051643920:
                if (!str.equals("homepage_nearby")) {
                    return null;
                }
                break;
            case -376425896:
                if (!str.equals("homepage_profile")) {
                    return null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("from", "from_main");
                return bundle;
            case 910467728:
                if (!str.equals("homepage_home")) {
                    return null;
                }
                return getMainFragmentBundle(intent);
            case 910603205:
                if (!str.equals("homepage_mall")) {
                    return null;
                }
                break;
            case 1873501849:
                if (!str.equals("homepage_shopping")) {
                    return null;
                }
                break;
            default:
                return null;
        }
        return intent.getExtras();
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public Fragment getItemForPagerInMainFragment(int i, String eventType) throws Resources.NotFoundException {
        Fragment fragmentLIZIZ;
        int dimensionPixelSize;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        switch (i) {
            case 1:
                fragmentLIZIZ = C2397141Ilx.LIZIZ.LJJLIIIJILLIZJL().LIZIZ();
                break;
            case 7:
                List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
                fragmentLIZIZ = C2401111IsM.LIZIZ.LLLI();
                break;
            case 8:
                fragmentLIZIZ = new C1BS6();
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                if (FamiliarTabService.INSTANCE.isStoryFlowCacheFilterReadEnable()) {
                    Bundle bundle = new Bundle();
                    try {
                        dimensionPixelSize = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.fee309", "gfrbty", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("FeedFragmentFactory", e.getMessage() + Log.getStackTraceString(e));
                        dimensionPixelSize = 0;
                    }
                    bundle.putInt("top_space", ScreenUtils.getStatusBarHeight());
                    bundle.putInt("familiar_page_top_bar_space", dimensionPixelSize);
                    int i2 = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Boolean bool = Boolean.TRUE;
                    c14he.getClass();
                    bundle.putInt("bottom_space", C14HE.LJI(bool));
                    fragmentLIZIZ = new StoryFlowFragment();
                    fragmentLIZIZ.setArguments(bundle);
                    break;
                } else {
                    fragmentLIZIZ = new FeedFamiliarFragment();
                    break;
                }
            case 31:
                fragmentLIZIZ = C1AI0.LIZIZ.getFeedLearningFragment();
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                fragmentLIZIZ = C1027220cjF.LIZIZ().createMallEntranceFragment();
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                fragmentLIZIZ = C1BKR.LIZIZ.LJIILL();
                break;
            case 49:
                fragmentLIZIZ = LiveOuterService.LLLLLLIL().LLLLIILLL().LIZIZ();
                break;
            case 52:
                GrowthShoppingDowngradeImpl.LJIL().LIZJ();
                fragmentLIZIZ = null;
                break;
            case 64:
                fragmentLIZIZ = NovelHomepageServiceDefault.LIZ().createNovelFragment();
                break;
            case 70:
                fragmentLIZIZ = MultipleContentServiceDefaultImpl.LIZLLL().LIZJ();
                break;
            case 74:
                fragmentLIZIZ = IMLVideoChannelService.CC.get().LJIIZILJ();
                break;
            case 81:
                fragmentLIZIZ = LVTServiceImpl.LJJI().LJIIL();
                break;
            default:
                C1BTA c1bta = C1BTA.LIZIZ;
                String tabId = c1bta.getTabId(i);
                if (c1bta.LJIILLIIL(tabId) && c1bta.LJIIJ(tabId, "homepage_home")) {
                    String strLJJIFFI = c1bta.LJJIFFI(tabId);
                    if (strLJJIFFI == null) {
                        strLJJIFFI = "";
                    }
                    ALog.e("getcontainerType feedFragmentFactory", strLJJIFFI);
                    fragmentLIZIZ = FeedTabUgServiceImpl.LIZLLL().LIZIZ(ActivityTopicTabServiceImpl.LJJIII().LIZ(tabId), tabId, strLJJIFFI);
                    break;
                } else {
                    fragmentLIZIZ = new C20234413zf();
                    break;
                }
                break;
        }
        if (!(fragmentLIZIZ instanceof C1B2O)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid fragment ");
            sb.append(fragmentLIZIZ);
            sb.append(", type: ");
            sb.append(i);
            sb.append(", eventType: ");
            sb.append(eventType);
            String strRelease = StringBuilderCache.release(sb);
            ALog.e("FeedFragmentFactory", strRelease);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("FeedFragmentFactory: ");
            sb2.append(strRelease);
            EnsureManager.ensureNotReachHere(new RuntimeException(StringBuilderCache.release(sb2)));
        }
        Bundle arguments = fragmentLIZIZ.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", i);
        arguments.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", eventType);
        fragmentLIZIZ.setArguments(arguments);
        return fragmentLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public void addTabToMainPageFragment(InterfaceC1020910cZ4 mTabChangeManager, Intent intent, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(mTabChangeManager, "mTabChangeManager");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        addTabToMainPageFragmentNew(mTabChangeManager, intent, activity);
    }

    private final void addTabToMainPageFragmentNew(InterfaceC1020910cZ4 interfaceC1020910cZ4, Intent intent, FragmentActivity fragmentActivity) {
        String str;
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(fragmentActivity).g;
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        for (String str2 : C2208461BOv.LIZIZ().LIZJ()) {
            C1BTA c1bta = C1BTA.LIZIZ;
            if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            Class<?> clsLJIILJJIL = c1bta.LJIILJJIL(fragmentActivity, str);
            if (clsLJIILJJIL == null) {
                C790970Utg c790970Utg = C790970Utg.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment null, tab id: ");
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c790970Utg.getClass();
                    PLog.LIZJ("addTabToMainPageFragmentNew", strRelease);
                }
            } else {
                Bundle bundleByTabId = getBundleByTabId(str2, intent);
                c2209381BSj.LIZIZ(-1, "page_feed", C2208711BPu.LIZLLL(str2), true, false);
                interfaceC1020910cZ4.Of(bundleByTabId, C2208711BPu.LIZJ(str2), clsLJIILJJIL);
            }
        }
    }
}
