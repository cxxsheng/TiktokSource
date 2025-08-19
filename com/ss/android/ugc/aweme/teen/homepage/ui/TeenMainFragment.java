package com.ss.android.ugc.aweme.teen.homepage.ui;

import X.C1300120jpP;
import X.C1495505mY;
import X.C1495905mc;
import X.C437920Gzb;
import X.InterfaceC1303770jvI;
import X.InterfaceC1303780jvJ;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.homepage.api.services.HomepageServiceProxy;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVMKt;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.homepage.ui.proxy.TeenMainFragmentProxy;
import com.ss.android.ugc.aweme.teen.host.service.eyeprotection.EyeProtectionManager;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TeenMainFragment extends AbsFragment implements InterfaceC1303770jvI, InterfaceC1303780jvJ {
    public C1495905mc lifeCycleCallback;
    public final Lazy netWorkStateReceiver$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(267));
    public final Lazy feedStatusActivityVM$delegate = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 816));
    public final Lazy homePageTabVM$delegate = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 817));
    public final TeenMainFragmentProxy mainFragmentProxy = new TeenMainFragmentProxy();

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/homepage/ui/TeenMainFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenMainFragment";
    }

    @Override // X.InterfaceC1303780jvJ
    public boolean isHomepageVisible() {
        return HomepageServiceProxy.INSTANCE.isHomepageVisible();
    }

    private final TeenFeedStatusVM getFeedStatusActivityVM() {
        return (TeenFeedStatusVM) this.feedStatusActivityVM$delegate.getValue();
    }

    private final HomePageTabActivityVM getHomePageTabVM() {
        return (HomePageTabActivityVM) this.homePageTabVM$delegate.getValue();
    }

    public final C437920Gzb getNetWorkStateReceiver() {
        return (C437920Gzb) this.netWorkStateReceiver$delegate.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Application application;
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LocalBroadcastManager.getInstance(activity).unregisterReceiver(getNetWorkStateReceiver());
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (application = activity2.getApplication()) != null) {
            application.unregisterActivityLifecycleCallbacks(this.lifeCycleCallback);
        }
        this.lifeCycleCallback = null;
        Lazy<EyeProtectionManager> lazy = EyeProtectionManager.LIZLLL;
        C1495505mY.LIZ().LIZ = true;
        TeenModeServiceProxy.INSTANCE.onAppQuit();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.05mc] */
    public final void initEyeProtection(FragmentActivity activity) {
        Lazy<EyeProtectionManager> lazy = EyeProtectionManager.LIZLLL;
        C1495505mY.LIZ().LIZIZ();
        if (C1495505mY.LIZ().LIZJ) {
            EyeProtectionManager eyeProtectionManagerLIZ = C1495505mY.LIZ();
            eyeProtectionManagerLIZ.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!eyeProtectionManagerLIZ.LIZJ) {
                eyeProtectionManagerLIZ.LIZ(activity, false);
            } else {
                Window window = activity.getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                EyeProtectionManager.LIZJ(eyeProtectionManagerLIZ, window, null, false, 2);
            }
        }
        this.lifeCycleCallback = new Application.ActivityLifecycleCallbacks() { // from class: X.05mc
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Lazy<EyeProtectionManager> lazy2 = EyeProtectionManager.LIZLLL;
                EyeProtectionManager eyeProtectionManagerLIZ2 = C1495505mY.LIZ();
                eyeProtectionManagerLIZ2.getClass();
                if (!eyeProtectionManagerLIZ2.LIZJ) {
                    eyeProtectionManagerLIZ2.LIZ(activity2, false);
                    return;
                }
                Window window2 = activity2.getWindow();
                Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
                EyeProtectionManager.LIZJ(eyeProtectionManagerLIZ2, window2, null, false, 2);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity2, Bundle bundle) {
                C01PC c01pc;
                Intrinsics.checkNotNullParameter(activity2, "activity");
                List<String> list = C1295300jhd.LIZ;
                if (C1295300jhd.LIZ() && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                    String name = activity2.getClass().getName();
                    try {
                        SettingsManager settingsManager = SettingsManager.getInstance();
                        c01pc = C01PD.LIZ;
                        C01PC c01pc2 = (C01PC) settingsManager.getValueSafely("teen_pad_other_config", C01PC.class, c01pc);
                        if (c01pc2 != null) {
                            c01pc = c01pc2;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com.set1.tee65", "g", "java/lang/Exception", ProfileManager.VERSION);
                        c01pc = C01PD.LIZ;
                    }
                    List<String> listLIZ = c01pc.LIZ();
                    if (listLIZ == null || listLIZ.isEmpty()) {
                        listLIZ = C1295300jhd.LIZ;
                    }
                    if (listLIZ.contains(name)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity2, 1);
                    }
                }
            }
        };
        Application application = activity.getApplication();
        C1495905mc c1495905mc = this.lifeCycleCallback;
        Intrinsics.checkNotNull(c1495905mc);
        application.registerActivityLifecycleCallbacks(c1495905mc);
    }

    @Override // X.InterfaceC1303770jvI
    public boolean interruptBack(FragmentActivity activity) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ScrollSwitchViewModel scrollSwitchViewModel = ScrollSwitchViewModel.Companion.get(activity);
        if (!scrollSwitchViewModel.isCurrentPager("teen_page_feed")) {
            scrollSwitchViewModel.setCurrentPager("teen_page_feed");
            return true;
        }
        if (!TeenFeedStatusVMKt.isInCleanMode(getFeedStatusActivityVM())) {
            return false;
        }
        if (HomePageTabActivityVMKt.getHomePageTopTabPos(getHomePageTabVM()) == 0) {
            i = 3;
        } else {
            i = 0;
        }
        TeenFeedStatusVM feedStatusActivityVM = getFeedStatusActivityVM();
        if (feedStatusActivityVM != null) {
            feedStatusActivityVM.setCleanMode(Integer.valueOf(i), false);
        }
        TeenFeedStatusVM feedStatusActivityVM2 = getFeedStatusActivityVM();
        if (feedStatusActivityVM2 != null) {
            feedStatusActivityVM2.setCleanModeControlVis(Integer.valueOf(i), false);
        }
        TeenFeedStatusVM feedStatusActivityVM3 = getFeedStatusActivityVM();
        if (feedStatusActivityVM3 != null) {
            feedStatusActivityVM3.mobCleanModeExit(Integer.valueOf(i));
        }
        return true;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(this, "<this>");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            long j = C1300120jpP.LIZ(activity).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSessionManager.LJFF(j, "section_fragment_teen_main_page_view_created");
        }
        super.onCreate(bundle);
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        this.mainFragmentProxy.LIZ(activity2);
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            iTeenProfileService.init();
        }
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS553S0200000_28(activity2, this, 81), AFLambdaS326S0000000_28.get$arr$(583));
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            long j2 = C1300120jpP.LIZ(activity3).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSessionManager.LIZIZ(j2, "section_fragment_teen_main_page_view_created");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Context context;
        ITeenHomepageService iTeenHomepageService;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mainFragmentProxy.getClass();
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        Activity activity = UiExtKt.getActivity(context);
        if (activity != null && (((iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class))) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = iTeenHomepageService.LIZIZ(activity, R.layout.__res_0x7f0d3678, "HomepageNitaView")) != null) || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3678, viewGroup, false)) != null)) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3678, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
