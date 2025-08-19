package com.bytedance.locallife.aweme.groupon.basicmodule.location.dialog;

import X.AbstractC999110bzu;
import X.C0L19;
import X.C0L2B;
import X.C1000390c1y;
import X.C1000420c21;
import X.C1002310c54;
import X.C1006130cBE;
import X.C1009660cGv;
import X.C213000lB;
import X.C972830bJW;
import X.C980010bV6;
import Y.ACListenerS254S0200000_23;
import Y.ACListenerS549S0100000_23;
import Y.ADListenerS709S0100000_23;
import android.app.Activity;
import android.app.Dialog;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyLocationDialog extends AbstractC999110bzu {
    public static final NearbyLocationDialog LIZLLL = new NearbyLocationDialog();
    public static final String LJ = "NearbyLocationDialog";

    @Override // X.InterfaceC787540Uo9
    public final int getLevel() {
        return 101;
    }

    @Override // X.AbstractC999110bzu
    public final boolean LIZLLL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (!C1006130cBE.LIZIZ) {
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (companion.isLocationPermissionsGranted() || !C1006130cBE.LIZ()) {
                if (!companion.isLocationServiceEnabled() && C1006130cBE.LIZIZ()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC787540Uo9
    public final boolean LIZIZ(Activity activity, NearbyPageType pageType, String from) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if ((!Intrinsics.areEqual(from, "from_set_user_visible_hint") && !Intrinsics.areEqual(from, "from_cold_boot")) || C1006130cBE.LIZIZ) {
            return false;
        }
        if (!C1006130cBE.LIZ() && !C1006130cBE.LIZIZ()) {
            return false;
        }
        if (!C213000lB.LIZ) {
            CrashlyticsWrapper.log(LJ, "NearbyShowLocationDialogSetting.enableShow is false");
            return false;
        }
        C972830bJW<CommonResourceAbility> c972830bJW = CommonResourceAbility.LJIILL;
        CommonResourceAbility commonResourceAbilityLIZ = C980010bV6.LIZ(pageType, false, null);
        if (commonResourceAbilityLIZ != null && !commonResourceAbilityLIZ.LIZIZ(ICommonResourceAbility.DialogVoidType.NORMAL, "dialog", "location_dialog").LIZ) {
            return false;
        }
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if ((companion.isLocationServiceEnabled() || !C1006130cBE.LIZIZ()) && (companion.isLocationPermissionsGranted() || !C1006130cBE.LIZ())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0c1P, java.lang.Object] */
    @Override // X.InterfaceC787540Uo9
    public final void LIZ(Activity activity, final NearbyPageType pageType, Function0<Unit> dismissListener) {
        Keva repo;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        LIZJ(pageType, true);
        final ?? r8 = new C0L2B() { // from class: X.0c1P
            @Override // X.C0L2B
            public final void onPermissionDenied() {
                C972830bJW<CommonResourceAbility> c972830bJW = CommonResourceAbility.LJIILL;
                CommonResourceAbility commonResourceAbilityLIZ = C980010bV6.LIZ(pageType, false, null);
                if (commonResourceAbilityLIZ != null) {
                    commonResourceAbilityLIZ.LJI();
                }
            }

            @Override // X.C0L2B
            public final void onPermissionGranted() {
                SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(C1000400c1z.LIZLLL, null);
                C994460bsP c994460bsP = new C994460bsP(false, null, null, 63);
                NearbyPageType nearbyPageType = pageType;
                Intrinsics.checkNotNullParameter(nearbyPageType, "<set-?>");
                c994460bsP.LIZJ = nearbyPageType;
                C1009660cGv.LIZ(c994460bsP);
            }
        };
        final ALambdaS548S0200000_23 aLambdaS548S0200000_23 = new ALambdaS548S0200000_23((Function0) dismissListener, (Function0<Unit>) pageType, (NearbyPageType) 0);
        TokenCert tokenCert = C1000390c1y.LIZ;
        if (activity.isFinishing()) {
            CrashlyticsWrapper.log("LocationUtils", "activity is finish");
            return;
        }
        if (!C213000lB.LIZ) {
            CrashlyticsWrapper.log("LocationUtils", "NearbyShowLocationDialogSetting.enableShow is false");
            return;
        }
        if (!C1006130cBE.LIZ() && !C1006130cBE.LIZIZ()) {
            CrashlyticsWrapper.log("LocationUtils", String.format("canShowLocationDialog():%b\tcanShowLocationSettingDialog():%b\tignoreFrequency%b", Boolean.valueOf(C1006130cBE.LIZ()), Boolean.valueOf(C1006130cBE.LIZIZ()), Boolean.FALSE));
            return;
        }
        CrashlyticsWrapper.log("LocationUtils", String.format("isLocationServiceEnabled():%b,isLocationPermissionsGranted():%b,ignoreFrequency:%b,canShowLocationSettingDialog():%b,canShowLocationDialog():%b", Boolean.valueOf(SimpleLocationHelper.isLocationServiceEnabled()), Boolean.valueOf(SimpleLocationHelper.isLocationPermissionsGranted()), Boolean.FALSE, Boolean.valueOf(C1006130cBE.LIZIZ()), Boolean.valueOf(C1006130cBE.LIZ())));
        if (!SimpleLocationHelper.isLocationPermissionsGranted() && C1006130cBE.LIZ()) {
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("location_notify");
            mobClickObtain.setLabelName("click_nearby");
            MobClickHelper.onEvent(mobClickObtain);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
            C1002310c54.LIZJ("location_permission_show", eventMapBuilderNewBuilder.builder());
            C1009660cGv.LIZ(new C1000420c21());
            if (!C1006130cBE.LIZJ(activity) && (repo = Keva.getRepo("poi_repo")) != null && repo.getBoolean("has_request_permission", false)) {
                DmtDialog.Builder builder = new DmtDialog.Builder(activity);
                builder.setTitle(R.string.__res_0x7f1161b2);
                builder.setMessage(R.string.__res_0x7f1161b1);
                builder.setPositiveButton(R.string.__res_0x7f1161a9, new ACListenerS254S0200000_23(activity, aLambdaS548S0200000_23, 1));
                builder.setNegativeButton(R.string.__res_0x7f114fd6, new ACListenerS549S0100000_23(aLambdaS548S0200000_23, 1));
                builder.create().showDmtDialog();
            } else {
                final C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(activity);
                c0l19CreateRequestPermissionPopup.LJIIJ();
                SimpleLocationHelper.Companion.getINSTANCE().requestLocationPermissionWithCertification(activity, tokenCert, new C0L2B() { // from class: X.0cBD
                    @Override // X.C0L2B
                    public final void onPermissionDenied() {
                        c0l19CreateRequestPermissionPopup.LIZJ();
                        Keva repo2 = Keva.getRepo("poi_repo");
                        if (repo2 != null) {
                            repo2.storeBoolean("has_request_permission", true);
                        }
                        C0L2B c0l2b = r8;
                        if (c0l2b != null) {
                            c0l2b.onPermissionDenied();
                        }
                        Function0 function0 = aLambdaS548S0200000_23;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        C1006130cBE.LIZIZ = true;
                    }

                    @Override // X.C0L2B
                    public final void onPermissionGranted() {
                        C0L2B c0l2b = r8;
                        if (c0l2b != null) {
                            c0l2b.onPermissionGranted();
                        }
                        Function0 function0 = aLambdaS548S0200000_23;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        c0l19CreateRequestPermissionPopup.LIZJ();
                        Keva repo2 = Keva.getRepo("poi_repo");
                        if (repo2 != null) {
                            repo2.storeBoolean("has_request_permission", true);
                        }
                    }
                });
            }
            TerminalMonitor.monitorStatusRate("location_permission_alert_show", 1, null);
            Keva repo2 = Keva.getRepo("poi_repo");
            if (repo2 != null) {
                repo2.storeLong("show_location_dialog_time", System.currentTimeMillis());
            }
            C1006130cBE.LIZ = 0;
            return;
        }
        if (SimpleLocationHelper.isLocationServiceEnabled() || !C1006130cBE.LIZIZ()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_fresh");
        C1002310c54.LIZJ("location_setting_show", eventMapBuilderNewBuilder2.builder());
        C1009660cGv.LIZ(new C1000420c21());
        DmtDialog.Builder builder2 = new DmtDialog.Builder(activity);
        builder2.setIcon(R.drawable.__res_0x7f0815f7);
        builder2.setTitle(R.string.__res_0x7f11545f);
        builder2.setMessage(R.string.__res_0x7f11545e);
        builder2.setLandscape(PadCommonServiceImpl.LIZJ().LIZIZ());
        builder2.setPositiveButton(R.string.__res_0x7f11545a, new ACListenerS549S0100000_23(activity, 2));
        builder2.setNegativeButton(R.string.__res_0x7f114fd6, new ACListenerS549S0100000_23(r8, 3));
        Dialog dialogShowDmtDialog = builder2.create().showDmtDialog();
        TerminalMonitor.monitorStatusRate("location_permission_alert_show", 1, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDmtDialog, new ADListenerS709S0100000_23(aLambdaS548S0200000_23, 2));
        Keva repo3 = Keva.getRepo("poi_repo");
        if (repo3 != null) {
            repo3.storeLong("show_location_setting_dialog_time", System.currentTimeMillis());
        }
        C1006130cBE.LIZ = 0;
    }
}
