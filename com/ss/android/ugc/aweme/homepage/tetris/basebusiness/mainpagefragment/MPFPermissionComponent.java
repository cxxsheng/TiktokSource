package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C039G;
import X.C0HDD;
import X.C0L19;
import X.C0O4K;
import X.C1255720ifn;
import X.C15LU;
import X.C1671190tTu;
import X.C20545915La;
import X.C21616919c4;
import X.C21617119c6;
import X.C454070HkY;
import X.C773340UFd;
import X.InterfaceC1339640kr9;
import X.InterfaceC21617519cA;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.AuthorBox;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiment.DisableRequestLocationPermission;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.mix.util.AgreePrivacyLaunchUtils;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public final class MPFPermissionComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection e;
    public C0L19 a;
    public InterfaceC21617519cA b;
    public boolean c;
    public boolean d;

    static {
        ArrayList arrayList = new ArrayList(4);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPermissionComponent";
    }

    public final void LLIIIZ() {
        InterfaceC21617519cA interfaceC21617519cA = this.b;
        if (interfaceC21617519cA != null) {
            interfaceC21617519cA.LJ();
        }
        this.b = null;
        C0L19 c0l19 = this.a;
        if (c0l19 != null) {
            c0l19.LIZJ();
        }
        ALog.i("MPFPermissionComponent", "dismissPermissionHint");
        this.c = false;
        this.d = false;
        EventBusWrapper.post(new Object() { // from class: X.19c9
        });
        EventBusWrapper.post(new Object() { // from class: X.19cB
        });
        EventBusWrapper.post(new C1255720ifn(false));
    }

    public final void LLI() {
        DefaultHomePageFlavorService.LJIJJ().LJIIIZ();
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(getActivity(), "android.permission.POST_NOTIFICATIONS") != 0) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("push_permission_toast_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "doRequestNotificationPermission", "()V", "0");
            if (C454070HkY.LIZ().requestPushPermissionV2(getActivity(), new IPushPermissionRequestCallback() { // from class: X.19c5
                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                public final void onPermissionDenied() {
                    this.LIZ.getClass();
                    MPFPermissionComponent.LLIIII(false);
                    this.LIZ.LLIIIZ();
                }

                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                public final void onPermissionGranted() {
                    this.LIZ.getClass();
                    MPFPermissionComponent.LLIIII(true);
                    this.LIZ.LLIIIZ();
                }
            })) {
                EventBusWrapper.post(new C1255720ifn(true));
                this.c = true;
            }
            CleanModeServiceImpl.LJJIIJZLJL().markXiaomiPushPermissionGranted();
            return;
        }
        LLIIIZ();
    }

    public static void LLIIII(boolean z) {
        String str;
        if (z) {
            str = "Allow";
        } else {
            str = "Don't Allow";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_permission_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "mobPushPermissionResult", "(Z)V", "0");
    }

    public final void LLFZ(final C773340UFd c773340UFd) {
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        FragmentActivity activity = getActivity();
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-privacy_main_request_access_location");
        C15LU c15lu = new C15LU() { // from class: X.16bk
            @Override // X.C15LU
            public final void onPermissionGranted() {
                this.a.LLIIIL(c773340UFd);
            }

            @Override // X.C15LU
            public void onPermissionEvent(int i, String str) {
                C20546815Lj.onPermissionEvent(this, i, str);
            }

            @Override // X.C15LU
            public final void LIZ(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                this.a.LLIIIL(c773340UFd);
            }
        };
        C20545915La c20545915La = new C20545915La();
        int i = 0;
        c20545915La.LIZ = false;
        c20545915La.LIZIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_index=");
        if (c773340UFd != null) {
            i = c773340UFd.LIZ;
        }
        sb.append(i);
        c20545915La.LJI = StringBuilderCache.release(sb);
        iPoiServiceLLJJJJLIIL.LJJJJL(activity, tokenCertWith, "home_page", c15lu, c20545915La, Boolean.FALSE);
        C0L19 c0l19 = this.a;
        if (c0l19 != null) {
            c0l19.LIZJ();
        }
        C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(getActivity());
        this.a = c0l19CreateRequestPermissionPopup;
        if (c0l19CreateRequestPermissionPopup != null) {
            c0l19CreateRequestPermissionPopup.LJIIJ();
        }
        MainTabPreferences mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(getActivity(), MainTabPreferences.class);
        if (mainTabPreferences != null) {
            mainTabPreferences.setHasLocationPopupShown(true);
        }
        CrashlyticsWrapper.log(4, "MPFPermissionComponent", "request location permission");
    }

    public final void LLII(boolean z) {
        LocationManager locationManager;
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_open", z ? 1 : 0);
        try {
            Object systemService = getActivity().getSystemService("location");
            if ((systemService instanceof LocationManager) && (locationManager = (LocationManager) systemService) != null) {
                if (locationManager.isProviderEnabled("gps")) {
                    i = 1;
                } else {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("device_gps_open", i);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.tet.bas8.mai8.mpf2", "mloc1resta1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("location_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "mobLocationRequestState", "(Z)V", "0");
    }

    public final void LLIIIL(C773340UFd c773340UFd) {
        if (ContextCompat.checkSelfPermission(getActivity(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-bpea_main_tryLocate_after_permission"), null);
            LLII(true);
            PermissionStateReporter.LIZ().LIZIZ();
        } else {
            LLII(false);
        }
        if (c773340UFd != null && c773340UFd.LIZIZ) {
            InterfaceC21617519cA interfaceC21617519cA = this.b;
            if (interfaceC21617519cA != null) {
                interfaceC21617519cA.LJ();
            }
            this.b = null;
            C0L19 c0l19 = this.a;
            if (c0l19 != null) {
                c0l19.LIZJ();
            }
            ALog.i("MPFPermissionComponent", "dismissPermissionHint");
            return;
        }
        LLI();
    }

    @Subscribe
    public final void onRequestLocationPermissionEvent(C773340UFd c773340UFd) {
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return;
        }
        CrashlyticsWrapper.log(4, "MPFPermissionComponent", "receive request location event");
        DisableRequestLocationPermission.LIZ.getClass();
        if (((Boolean) DisableRequestLocationPermission.LIZIZ.getValue()).booleanValue()) {
            CrashlyticsWrapper.log(4, "MPFPermissionComponent", "disable request location");
            return;
        }
        MainTabPreferences mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(getActivity(), MainTabPreferences.class);
        if ((mainTabPreferences != null && mainTabPreferences.hasLocationPopupShown(false)) || C21616919c4.LIZ("android.permission.ACCESS_FINE_LOCATION")) {
            return;
        }
        LLFZ(c773340UFd);
    }

    @Subscribe(sticky = true)
    public final void requestPermission(final C1671190tTu event) {
        final String enterFrom;
        InterfaceC1339640kr9 interfaceC1339640kr9;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getActivity() == null) {
            return;
        }
        Fragment fragment = getFragment();
        if (fragment != null && !fragment.isResumed()) {
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (lifecycle = fragment2.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.19c0
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event2) {
                        if (event2 == Lifecycle.Event.ON_RESUME) {
                            onResumed();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResumed() {
                        Lifecycle lifecycle2;
                        Fragment fragment3 = this.a.getFragment();
                        if (fragment3 != null && (lifecycle2 = fragment3.getLifecycle()) != null) {
                            lifecycle2.removeObserver(this);
                        }
                        this.a.requestPermission(event);
                    }
                });
            }
            HomepageCommonService.LJII().LJJJ(false);
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return;
        }
        Lazy lazy = AgreePrivacyLaunchUtils.LIZ;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Keva) value).getLong("ug_agree_privacy_first_Launch", -1L) != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time is ");
            Object value2 = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            sb.append(((Keva) value2).getLong("ug_agree_privacy_first_Launch", -1L));
            sb.append(' ');
            ALog.d("ColdLaunchUtils", StringBuilderCache.release(sb));
        } else {
            Object value3 = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((Keva) value3).storeLong("ug_agree_privacy_first_Launch", System.currentTimeMillis());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("storeAgreePrivacyLaunchTime is ");
            sb2.append(System.currentTimeMillis());
            ALog.d("ColdLaunchUtils", StringBuilderCache.release(sb2));
            AgreePrivacyLaunchUtils.LIZIZ = true;
        }
        this.b = event.LIZ;
        Object sp = HomeSpManager.getSP(getActivity(), MainTabPreferences.class);
        Intrinsics.checkNotNullExpressionValue(sp, "getSP(...)");
        MainTabPreferences mainTabPreferences = (MainTabPreferences) sp;
        StringBuilder sb3 = new StringBuilder("request permissions ");
        sb3.append(mainTabPreferences.hasReadPhoneStateRequested());
        sb3.append(',');
        C21617119c6 c21617119c6 = C21617119c6.LIZ;
        c21617119c6.getClass();
        sb3.append(SettingsManager.getInstance().getBooleanValue("recommend_feed_location_permission", true));
        CrashlyticsWrapper.log(4, "MPFPermissionComponent", sb3.toString());
        if (PermissionUtils.LIZIZ(getActivity()) != 0 || (!C21616919c4.LIZ("android.permission.ACCESS_FINE_LOCATION") && !mainTabPreferences.hasReadPhoneStateRequested())) {
            mainTabPreferences.setReadPhoneStateRequested(true);
            ActivityResultCaller fragment3 = getFragment();
            if (fragment3 != null) {
                if (!(fragment3 instanceof InterfaceC1339640kr9) || (interfaceC1339640kr9 = (InterfaceC1339640kr9) fragment3) == null || (enterFrom = interfaceC1339640kr9.getEnterFrom()) == null) {
                    enterFrom = "";
                }
            } else {
                enterFrom = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("read_phone_state_show", mapBuilder, "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "requestPermission", "(Lcom/ss/android/ugc/aweme/main/dialogmanager/PermissionEvent;)V", "0");
            if (PermissionUtils.LIZIZ(getActivity()) != 0) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("idfa_show", mapBuilder, "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "requestPermission", "(Lcom/ss/android/ugc/aweme/main/dialogmanager/PermissionEvent;)V", "0");
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(getActivity(), TokenCert.Companion.with("bpea-privacy_main_request_readphone"));
                ezPermissionRequestBuilderWith.permissions("android.permission.READ_PHONE_STATE");
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.19by
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        String str;
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        MPFPermissionComponent mPFPermissionComponent = this.a;
                        mPFPermissionComponent.getClass();
                        String str2 = SmartPhoneSDKHelper.LIZ;
                        AnonymousClass1199.LIZ.getClass();
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_phone_state_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "onGetReadPhoneStatePermission", "(I[Ljava/lang/String;[I)V", "0");
                        C21617119c6.LIZ.getClass();
                        if (SettingsManager.getInstance().getBooleanValue("recommend_feed_location_permission", true)) {
                            mPFPermissionComponent.LLI();
                        } else {
                            mPFPermissionComponent.LLFZ(null);
                        }
                        if (z) {
                            str = AuthorBox.TYPE;
                        } else {
                            str = "reject";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom);
                        eventMapBuilderNewBuilder2.appendParam("target", str);
                        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("idfa_notify_click", mapBuilder2, "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent$requestPermission$2", "onResult", "(ZLjava/util/List;Ljava/util/List;)V", "0");
                    }
                });
                C0L19 c0l19 = this.a;
                if (c0l19 != null) {
                    c0l19.LIZJ();
                }
                ALog.i("MPFPermissionComponent", "dismissPermissionHint");
                C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(getActivity());
                this.a = c0l19CreateRequestPermissionPopup;
                if (c0l19CreateRequestPermissionPopup != null) {
                    c0l19CreateRequestPermissionPopup.LJIILJJIL();
                    return;
                }
                return;
            }
            c21617119c6.getClass();
            if (!SettingsManager.getInstance().getBooleanValue("recommend_feed_location_permission", true)) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("read_phone_state_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPermissionComponent", "requestPermission", "(Lcom/ss/android/ugc/aweme/main/dialogmanager/PermissionEvent;)V", "0");
                c21617119c6.getClass();
                if (SettingsManager.getInstance().getBooleanValue("recommend_feed_location_permission", true)) {
                    LLI();
                    return;
                } else {
                    LLFZ(null);
                    return;
                }
            }
            c21617119c6.getClass();
            if (SettingsManager.getInstance().getBooleanValue("recommend_feed_location_permission", true)) {
                LLI();
            } else {
                LLFZ(null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            return;
        }
        if (i == 102) {
            if (this.d) {
                LLIIIZ();
                LLIIII(C0HDD.LIZJ(getActivity()));
                return;
            }
            return;
        }
        if (i == 103) {
            if (this.c) {
                this.c = false;
                this.d = true;
                return;
            }
            return;
        }
        if (i == 104) {
            EventBusWrapper.unregister(this);
        }
    }
}
