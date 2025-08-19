package com.ss.android.ugc.aweme.detail.ultra.component.extra;

import X.C0L19;
import X.C0LOB;
import X.C1671190tTu;
import X.C21616919c4;
import X.InterfaceC21617519cA;
import android.location.LocationManager;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.AuthorBox;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public final class PermissionComponent extends C0LOB {
    public final Lazy b = IMExtKt.LJIIIZ(new ALambdaS875S0100000_44(this, 273));
    public InterfaceC21617519cA c;

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    public static boolean LJIJJLI() {
        if (Build.VERSION.SDK_INT >= 33) {
            return C21616919c4.LIZ("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
        }
        return C21616919c4.LIZ("android.permission.ACCESS_FINE_LOCATION");
    }

    public final void LJIJJ() {
        String[] strArr;
        if (LJIJJLI()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            strArr = new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
        } else {
            strArr = new String[]{"android.permission.ACCESS_FINE_LOCATION"};
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(LJIILL().getActivity(), TokenCert.Companion.with("bpea-bpea-privacy_feed_request_access_location"));
        ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(strArr, strArr.length));
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.19bz
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                PermissionComponent permissionComponent = this.a;
                permissionComponent.getClass();
                if (PermissionComponent.LJIJJLI()) {
                    permissionComponent.LJIL(true);
                    PermissionStateReporter.LIZ().LIZIZ();
                } else {
                    permissionComponent.LJIL(false);
                }
                if (permissionComponent.b.getValue() != null) {
                    ((C0L19) permissionComponent.b.getValue()).LIZJ();
                }
            }
        });
        ((C0L19) this.b.getValue()).LJIIJ();
    }

    public final void LJIL(boolean z) {
        LocationManager locationManager;
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_open", z ? 1 : 0);
        try {
            Object systemService = LJIILL().getActivity().getSystemService("location");
            if ((systemService instanceof LocationManager) && (locationManager = (LocationManager) systemService) != null) {
                if (locationManager.isProviderEnabled("gps")) {
                    i = 1;
                } else {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("device_gps_open", i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ul.com3.ext15.PermissionComponent", "mloc1resta1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("location_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent", "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent", "mobLocationRequestState", "(Z)V", "0");
    }

    @Subscribe(sticky = true)
    public final void requestPermission(C1671190tTu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragment = LJIILL().getFragment();
        if (fragment == null || !fragment.isResumed() || ComplianceServiceProvider.businessService().isGuestMode() || SettingsManager.getInstance().getBooleanValue("allow_request_permission_in_detailfragment", false)) {
            return;
        }
        this.c = event.LIZ;
        MainTabPreferences mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(LJIILL().getActivity(), MainTabPreferences.class);
        if (PermissionUtils.LIZIZ(LJIILL().getActivity()) != 0 || (!LJIJJLI() && !mainTabPreferences.hasReadPhoneStateRequested())) {
            mainTabPreferences.setReadPhoneStateRequested(true);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJIILL().Iw().LJJI());
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("read_phone_state_show", mapBuilder, "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent", "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent", "requestPermission", "(Lcom/ss/android/ugc/aweme/main/dialogmanager/PermissionEvent;)V", "0");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("idfa_show", mapBuilder, "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent", "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent", "requestPermission", "(Lcom/ss/android/ugc/aweme/main/dialogmanager/PermissionEvent;)V", "0");
            if (PermissionUtils.LIZIZ(LJIILL().getActivity()) != 0) {
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(LJIILL().getActivity(), TokenCert.Companion.with("bpea-privacy_feed_request_readphone"));
                ezPermissionRequestBuilderWith.permissions("android.permission.READ_PHONE_STATE");
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.19bw
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> list, List<String> list1) {
                        String str;
                        Intrinsics.checkNotNullParameter(list, "list");
                        Intrinsics.checkNotNullParameter(list1, "list1");
                        if (z) {
                            str = AuthorBox.TYPE;
                        } else {
                            str = "reject";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", this.a.LJIILL().Iw().LJJI());
                        eventMapBuilderNewBuilder2.appendParam("target", str);
                        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("idfa_notify_click", mapBuilder2, "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent", "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent$doRequestReadPhonePermission$1", "onResult", "(ZLjava/util/List;Ljava/util/List;)V", "0");
                        PermissionComponent permissionComponent = this.a;
                        permissionComponent.getClass();
                        String str2 = SmartPhoneSDKHelper.LIZ;
                        AnonymousClass1199.LIZ.getClass();
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_phone_state_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent", "com.ss.android.ugc.aweme.detail.ultra.component.extra.PermissionComponent", "onGetReadPhoneStatePermission", "(I[Ljava/lang/String;[I)V", "0");
                        InterfaceC21617519cA interfaceC21617519cA = permissionComponent.c;
                        if (interfaceC21617519cA != null) {
                            interfaceC21617519cA.LJ();
                        }
                        permissionComponent.LJIJJ();
                    }
                });
                ((C0L19) this.b.getValue()).LJIILJJIL();
                return;
            }
            LJIJJ();
        }
    }
}
