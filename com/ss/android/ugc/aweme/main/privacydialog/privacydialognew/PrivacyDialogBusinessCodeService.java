package com.ss.android.ugc.aweme.main.privacydialog.privacydialognew;

import X.C2252461CzB;
import X.C2252471CzC;
import X.InterfaceC833600WgF;
import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.timonkit.Timon;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.PrivacyDialogBusinessService;
import com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.privacy_dialog.IPrivacyDialogBusinessCodeService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PrivacyDialogBusinessCodeService implements IPrivacyDialogBusinessCodeService {
    public static volatile PrivacyDialogBusinessCodeService LJFF;
    public final String LIZ = "secret_notify_second_auth";
    public final String LIZIZ = "secret_notify_second_show";
    public final String LIZJ = "BusinessCodeService";
    public final C2252461CzB LIZLLL = new InterfaceC833600WgF() { // from class: X.1CzB
        @Override // X.InterfaceC833600WgF
        public final void LIZ() {
        }

        @Override // X.InterfaceC833600WgF
        public final void LIZIZ(Activity activity) {
        }

        @Override // X.InterfaceC833600WgF
        public final void LIZJ() {
        }

        @Override // X.InterfaceC833600WgF
        public final void LIZLLL(boolean z, Activity activity) {
        }

        @Override // X.InterfaceC833600WgF
        public final void LJ() {
        }

        @Override // X.InterfaceC833600WgF
        public final void LJI(Activity activity) {
        }

        @Override // X.InterfaceC833600WgF
        public final void onDismiss(DialogInterface dialogInterface) {
        }

        @Override // X.InterfaceC833600WgF
        public final void onReject() {
        }

        @Override // X.InterfaceC833600WgF
        public final void LJII() {
            C1245740iPh.LIZ().LJIIJJI("app_agreement_scene", false);
            C1255790ifu.LIZ();
            Timon.LJ();
            AppLog.setEnableEventInTouristMode(ComplianceBusinessServiceImpl.LIZ().openAppLogInBasicMode());
            AppLog.setTouristMode(true);
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).initStatisticLogger();
            SecApiImpl.LIZ().setParams();
            ALog.i(this.LIZ.LIZJ, "listenerBusinessComponent onEnterGuestMode");
        }

        @Override // X.InterfaceC833600WgF
        public final void LJFF(Activity activity) {
            C997103oM.LIZ.LJIIZILJ = System.currentTimeMillis();
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).onPrivacyDialogShow();
            ALog.i(this.LIZ.LIZJ, "listenerBusinessComponent onShow");
        }

        @Override // X.InterfaceC833600WgF
        public final void LJIIIIZZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Intrinsics.areEqual(type, "click_privacy_policy") && !Intrinsics.areEqual(type, "click_basic_service")) {
                if (Intrinsics.areEqual(type, "click_privacy_policy_guide")) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(this.LIZ.LIZ, EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService", "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerBusinessComponent$1", "onLinkedClick", "(Ljava/lang/String;Landroid/app/Dialog;Landroid/app/Activity;)V", "0");
                }
            } else {
                boolean z = JankDataManager.LJFF;
                C819780Vz3.LIZ().getClass();
                C997103oM.LIZ.LJ = false;
                WarmBootLogger.LIZ = false;
                C1289400jY7.LIZ();
            }
            ALog.i(this.LIZ.LIZJ, "listenerBusinessComponent onLinkedClick");
        }

        @Override // X.InterfaceC833600WgF
        public final void LJIIIZ(Activity activity, int i) {
            PrivacyFeedDescFlashOpt.LIZ = true;
            C20209013vZ.LIZ = System.currentTimeMillis();
            C1245740iPh.LIZ().LJIIJJI("app_agreement_scene", false);
            Timon.LJ();
            C1255790ifu.LIZ();
            CommonFeedServiceImpl.LJJJ().exitGuestMode();
            ProfileServiceImpl.LIZ().userConfirmPrivacyDialog();
            C997103oM.LIZ.LJIJ = System.currentTimeMillis();
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).actionAfterAgreePrivacyPolicy(activity);
            AppLog.onResume(activity);
            ALog.i(this.LIZ.LIZJ, "listenerBusinessComponent onAgree");
        }
    };
    public final C2252471CzC LJ = new InterfaceC833600WgF() { // from class: X.1CzC
        @Override // X.InterfaceC833600WgF
        public final void LIZ() {
        }

        @Override // X.InterfaceC833600WgF
        public final void LIZJ() {
        }

        @Override // X.InterfaceC833600WgF
        public final void LJ() {
        }

        @Override // X.InterfaceC833600WgF
        public final void onDismiss(DialogInterface dialogInterface) {
        }

        @Override // X.InterfaceC833600WgF
        public final void onReject() {
        }

        @Override // X.InterfaceC833600WgF
        public final void LJII() {
            C1105310elC.LIZ(1005, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1$onEnterGuestMode$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            }, "");
            ALog.i(this.LIZ.LIZJ, "listenerReportComponent onEnterGuestMode");
        }

        @Override // X.InterfaceC833600WgF
        public final void LJIIIIZZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
        }

        @Override // X.InterfaceC833600WgF
        public final void LJFF(Activity activity) {
            String simpleName;
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1$onShow$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            };
            if (activity != null) {
                simpleName = activity.getClass().getSimpleName();
            } else {
                simpleName = "";
            }
            C1105310elC.LIZ(0, bDNetworkTagContextProviderAdapter, simpleName);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", (String) null);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("secret_notify_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService", "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1", "onShow", "(Landroid/app/Dialog;Landroid/app/Activity;)V", "0");
            ALog.i(this.LIZ.LIZJ, "listenerReportComponent onShow");
        }

        @Override // X.InterfaceC833600WgF
        public final void LJI(Activity activity) {
            String simpleName;
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1$onOnCreate$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            };
            if (activity != null) {
                simpleName = activity.getClass().getSimpleName();
            } else {
                simpleName = "";
            }
            C1105310elC.LIZ(1000, bDNetworkTagContextProviderAdapter, simpleName);
            ALog.i(this.LIZ.LIZJ, "listenerReportComponent onOnCreate");
        }

        @Override // X.InterfaceC833600WgF
        public final void LIZIZ(Activity activity) {
            String simpleName;
            String simpleName2;
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1$onShowDetainmentDialog$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            };
            String simpleName3 = "";
            if (activity == null) {
                simpleName = "";
            } else {
                simpleName = activity.getClass().getSimpleName();
            }
            C1105310elC.LIZ(2, bDNetworkTagContextProviderAdapter, simpleName);
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter2 = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1$onShowDetainmentDialog$2
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            };
            if (activity == null) {
                simpleName2 = "";
            } else {
                simpleName2 = activity.getClass().getSimpleName();
            }
            C1105310elC.LIZ(1002, bDNetworkTagContextProviderAdapter2, simpleName2);
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter3 = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1$onShowDetainmentDialog$3
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            };
            if (activity != null) {
                simpleName3 = activity.getClass().getSimpleName();
            }
            C1105310elC.LIZ(1003, bDNetworkTagContextProviderAdapter3, simpleName3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(this.LIZ.LIZIZ, EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService", "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1", "onShowDetainmentDialog", "(Landroid/app/Dialog;Landroid/app/Activity;)V", "0");
            ALog.i(this.LIZ.LIZJ, "listenerReportComponent onShowDetainmentDialog");
        }

        @Override // X.InterfaceC833600WgF
        public final void LIZLLL(boolean z, Activity activity) {
            String simpleName;
            if (!z) {
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1$onOnWindowFocusChanged$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                };
                if (activity != null) {
                    simpleName = activity.getClass().getSimpleName();
                } else {
                    simpleName = "";
                }
                C1105310elC.LIZ(4, bDNetworkTagContextProviderAdapter, simpleName);
            }
            ALog.i(this.LIZ.LIZJ, "listenerReportComponent onOnWindowFocusChanged");
        }

        @Override // X.InterfaceC833600WgF
        public final void LJIIIZ(Activity activity, int i) {
            String simpleName;
            Integer num;
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1$onAgree$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            };
            String simpleName2 = "";
            if (activity == null) {
                simpleName = "";
            } else {
                simpleName = activity.getClass().getSimpleName();
            }
            C1105310elC.LIZ(1, bDNetworkTagContextProviderAdapter, simpleName);
            if (i == 0) {
                num = 1001;
            } else {
                if (i == 1) {
                    num = 1004;
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("secret_notify_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService", "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1", "onAgree", "(Landroid/app/Dialog;Landroid/app/Activity;I)V", "0");
                ALog.i(this.LIZ.LIZJ, "listenerReportComponent onAgree");
            }
            if (num != null) {
                num.intValue();
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter2 = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1$onAgree$2$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                };
                int iIntValue = num.intValue();
                if (activity != null) {
                    simpleName2 = activity.getClass().getSimpleName();
                }
                C1105310elC.LIZ(iIntValue, bDNetworkTagContextProviderAdapter2, simpleName2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("secret_notify_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService", "com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService$listenerReportComponent$1", "onAgree", "(Landroid/app/Dialog;Landroid/app/Activity;I)V", "0");
            ALog.i(this.LIZ.LIZJ, "listenerReportComponent onAgree");
        }
    };

    public static PrivacyDialogBusinessCodeService LIZIZ() {
        if (LJFF == null) {
            synchronized (PrivacyDialogBusinessCodeService.class) {
                if (LJFF == null) {
                    LJFF = new PrivacyDialogBusinessCodeService();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.privacy_dialog.IPrivacyDialogBusinessCodeService
    public final void LIZ() {
        PrivacyDialogBusinessService.LIZJ().LIZIZ(this.LIZLLL);
        PrivacyDialogBusinessService.LIZJ().LIZIZ(this.LJ);
    }
}
