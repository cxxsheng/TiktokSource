package com.ss.android.ugc.aweme.compliance.protection.timelock;

import X.C1314690kCu;
import X.C1IMO;
import X.C818910Vxe;
import X.C819790Vz4;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.MinorStatus;

/* loaded from: classes22.dex */
public class TimeLockRuler {
    public static boolean sLastContentFilterState;

    public static boolean getLastContentFilterState() {
        return sLastContentFilterState;
    }

    public static int getTeenageModeStatus() {
        return isContentFilterOn() ? 1 : 0;
    }

    public static boolean isTimeLockOn() {
        return isSelfTimeLockOn();
    }

    public static int getContentFilterFlag() {
        if (isContentFilterOn()) {
            return 2;
        }
        return 0;
    }

    public static String getContentFilterFlagText() {
        return Integer.toString(getContentFilterFlag());
    }

    public static int getLockTimeInMin() {
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            return TeenageModeManagerNew.LJFF();
        }
        TeenageModeManager.LIZ.getClass();
        return TeenageModeManager.LJFF();
    }

    public static SharePrefCacheItem<String> getSharePrefCache() {
        C1IMO c1imo = C818910Vxe.LIZ;
        if (c1imo.LJIILLIIL == null) {
            c1imo.LJIILLIIL = new SharePrefCacheItem<>("users_time_lock_setting", "");
        }
        return c1imo.LJIILLIIL;
    }

    public static boolean isSelfTimeLockOn() {
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            return TeenageModeManagerNew.LJIIIZ();
        }
        TeenageModeManager.LIZ.getClass();
        return TeenageModeManager.LJIIJ();
    }

    public static boolean isParentalPlatformContentFilterOn() {
        ComplianceSetting complianceSettingLIZ;
        MinorStatus minorStatus;
        ComplianceSetting complianceSettingLIZ2;
        MinorStatus minorStatus2;
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZIZ() != IParentalPlatformService.Role.CHILD || !AccountProxyService.userService().isLogin() || (complianceSettingLIZ = C819790Vz4.LIZ()) == null || (minorStatus = complianceSettingLIZ.getMinorStatus()) == null || !minorStatus.getMinorMode() || (complianceSettingLIZ2 = C819790Vz4.LIZ()) == null || (minorStatus2 = complianceSettingLIZ2.getMinorStatus()) == null || minorStatus2.getMinorModeType() != 1) {
            return false;
        }
        return true;
    }

    public static boolean isSelfContentFilterOn() {
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            return TeenageModeManagerNew.LJIIIIZZ();
        }
        TeenageModeManager.LIZ.getClass();
        if (TeenageModeManager.LJII()) {
            return TeenageModeManager.LJIIIZ();
        }
        if (TeenageModeManager.LIZJ != null && TeenModeSpHelper.LIZ().getInt("did_update", 3) == 1) {
            return true;
        }
        return false;
    }

    public static boolean isTeenModeON() {
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            return TeenageModeManagerNew.LJIIIIZZ();
        }
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        teenageModeManager.getClass();
        if (TeenageModeManager.LJII == -1) {
            if (isContentFilterOn()) {
                teenageModeManager.LJIILLIIL(1);
            } else {
                teenageModeManager.LJIILLIIL(0);
            }
        }
        if (TeenageModeManager.LJII != 1) {
            return false;
        }
        return true;
    }

    public static boolean isContentFilterOn() {
        boolean zIsSelfContentFilterOn = isSelfContentFilterOn();
        setLastContentFilterState(zIsSelfContentFilterOn);
        if (TeenageEERefactorExp.LIZIZ()) {
            if (!zIsSelfContentFilterOn && !C818910Vxe.LIZ.LJI().getCache().booleanValue()) {
                return false;
            }
            return true;
        }
        if (!zIsSelfContentFilterOn && !C818910Vxe.LIZ.LJI().getCache().booleanValue()) {
            TeenageModeManager.LIZ.getClass();
            C1314690kCu c1314690kCu = C1314690kCu.LIZ;
            if (!C1314690kCu.LIZIZ) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isRuleValid() {
        /*
            X.1IMO r0 = X.C818910Vxe.LIZ
            com.ss.android.ugc.aweme.app.SharePrefCacheItem r0 = r0.LJI()
            java.lang.Object r0 = r0.getCache()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 1
            java.lang.String r2 = "TimeLockRuler"
            if (r0 != 0) goto L1f
            X.0Vz4 r0 = X.C819790Vz4.LIZ
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r1 = X.C819790Vz4.LIZIZ()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.CHILD
            if (r1 != r0) goto L2f
        L1f:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto L2f
            java.lang.String r0 = "isRuleValid  true"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0)
            return r3
        L2f:
            boolean r1 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp.LIZIZ()
            java.lang.String r0 = "isRuleValid wellbeing on"
            if (r1 == 0) goto L67
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LIZ
            boolean r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LJIIIIZZ()
            if (r0 != 0) goto L65
            boolean r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LJIIIZ()
            if (r0 != 0) goto L65
            r0 = 0
        L4d:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0)
            boolean r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LJIIIIZZ()
            if (r0 != 0) goto L64
            boolean r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LJIIIZ()
            if (r0 != 0) goto L64
            r3 = 0
        L64:
            return r3
        L65:
            r0 = 1
            goto L4d
        L67:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.LJIIIZ()
            if (r0 != 0) goto L98
            boolean r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.LJIIJ()
            if (r0 != 0) goto L98
            r0 = 0
        L80:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0)
            boolean r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.LJIIIZ()
            if (r0 != 0) goto L97
            boolean r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.LJIIJ()
            if (r0 != 0) goto L97
            r3 = 0
        L97:
            return r3
        L98:
            r0 = 1
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler.isRuleValid():boolean");
    }

    public static void setLastContentFilterState(boolean z) {
        sLastContentFilterState = z;
    }

    public static boolean isEnableShowTeenageTip(int i) {
        if (isTeenModeON()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), i).show();
            return true;
        }
        return false;
    }
}
