package com.ss.android.ugc.aweme.compliance.protection.awemepaas_adapt.douyin;

import X.C01QW;
import X.C1315920kEt;
import X.C1IMO;
import X.C818910Vxe;
import X.C819790Vz4;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ShowTeenDialogFrom;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.awemepaas_adapt.service.ITeenModeFlavorService;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogNotShowExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogOptAB;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupTimeConfig;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupWindowStruct;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenModeFlavorServiceDefaultImpl implements ITeenModeFlavorService {
    public static volatile TeenModeFlavorServiceDefaultImpl LIZ;

    public static TeenModeFlavorServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenModeFlavorServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenModeFlavorServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.awemepaas_adapt.service.ITeenModeFlavorService
    public final boolean shouldShowTeenModeGuideDialog(ShowTeenDialogFrom showTeenDialogFrom) {
        int iIntValue;
        PopupTimeConfig popupTimeConfig;
        IMFPageAbility iMFPageAbility;
        Integer teensModeAlertCount;
        C1315920kEt.LIZ.getClass();
        if (!LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext())) {
            int iIntValue2 = C818910Vxe.LIZ.LJIILL().getCache().intValue();
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            ComplianceManager.LIZJ.getClass();
            ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
            if (complianceSettingLIZ != null && (teensModeAlertCount = complianceSettingLIZ.getTeensModeAlertCount()) != null) {
                iIntValue = teensModeAlertCount.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue2 >= iIntValue) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("teen alert show times more than max ");
                sb.append(complianceManager);
                sb.append(".getTeenModeAlertCount()");
                ALog.i("TeenModeGuideDialogUtils", StringBuilderCache.release(sb));
            } else {
                int iIntValue3 = ((Number) TeenDialogOptAB.LIZLLL.getValue()).intValue();
                String strCurrentShowTab = null;
                if (iIntValue3 != 0) {
                    String currentShowingDialog = "java/lang/Throwable";
                    if (iIntValue3 == TeenDialogOptAB.LIZIZ) {
                        TeenDialogOptAB.LIZ.getClass();
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            try {
                                if (DialogShowingManager.Companion.getInstance(currentActivity).isCommentPanelShowing(false)) {
                                    ALog.i("TeenDialogOptAB", "teen alert can't show because comment dialog showing.");
                                    return false;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tee.set1.TeenDialogOptAB", "commentDialogShowing", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    } else if (iIntValue3 == TeenDialogOptAB.LIZJ) {
                        TeenDialogOptAB.LIZ.getClass();
                        Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity2 != null) {
                            try {
                                currentShowingDialog = DialogShowingManager.Companion.getInstance(currentActivity2).getCurrentShowingDialog(false);
                                if (currentShowingDialog != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("teen alert can't show because homepage dialog ");
                                    sb2.append(currentShowingDialog);
                                    sb2.append(" showing.");
                                    ALog.i("TeenDialogOptAB", StringBuilderCache.release(sb2));
                                    return false;
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.tee.set1.TeenDialogOptAB", "getOtherShowingHomepageDialog", currentShowingDialog, ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                        }
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("is content filter on ");
                sb3.append(TimeLockRuler.isContentFilterOn());
                sb3.append("\trole : ");
                C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
                sb3.append(C819790Vz4.LIZIZ());
                ALog.i("TeenModeGuideDialogUtils", StringBuilderCache.release(sb3));
                if (!TimeLockRuler.isContentFilterOn() && C819790Vz4.LIZIZ() != IParentalPlatformService.Role.CHILD && C819790Vz4.LIZIZ() != IParentalPlatformService.Role.PARENT) {
                    boolean z = TeenModeSpHelper.LIZ().getBoolean("teen_dialog_not_show", false);
                    if (TeenDialogNotShowExp.LIZ() && z) {
                        return false;
                    }
                    C1IMO c1imo = C818910Vxe.LIZ;
                    if (c1imo.LJJIFFI == null) {
                        c1imo.LJJIFFI = new SharePrefCacheItem<>("teens_mode_dialog_last_shown_time", 0L);
                    }
                    Long cache = c1imo.LJJIFFI.getCache();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
                    Intrinsics.checkNotNull(cache);
                    calendar.setTimeInMillis(cache.longValue());
                    Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
                    calendar2.setTimeInMillis(jCurrentTimeMillis);
                    Intrinsics.checkNotNull(calendar);
                    Intrinsics.checkNotNull(calendar2);
                    if ((calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1)) || (jCurrentTimeMillis - cache.longValue()) / 1000 < C01QW.LIZ().LIZJ()) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Control showing dialog today, nowMillis=");
                        sb4.append(jCurrentTimeMillis);
                        sb4.append(" lastMillis=");
                        sb4.append(cache);
                        sb4.append(" alertFrequencyControlSec=");
                        sb4.append(C01QW.LIZ().LIZJ());
                        ALog.i("TeenModeGuideDialogUtils", StringBuilderCache.release(sb4));
                        return false;
                    }
                    ComplianceManager complianceManager2 = ComplianceManager.LIZ;
                    PopupWindowStruct popupWindowStructLIZLLL = ComplianceManager.LIZLLL();
                    if (popupWindowStructLIZLLL != null && (popupTimeConfig = popupWindowStructLIZLLL.getPopupTimeConfig()) != null && popupTimeConfig.getStrategy() != 0) {
                        int strategy = popupTimeConfig.getStrategy();
                        if (strategy != 1) {
                            if (strategy != 2) {
                                if (strategy == 3) {
                                    C1315920kEt.LIZ.getClass();
                                    int iLIZLLL = C1315920kEt.LIZLLL(calendar2);
                                    if (C1315920kEt.LJ > 0) {
                                        if (((int) (System.currentTimeMillis() / 86400000)) != C1315920kEt.LJ) {
                                            C1315920kEt.LIZIZ();
                                        }
                                    } else {
                                        int i = TeenModeSpHelper.LIZ().getInt("teen_mode_guide_show_time", 0);
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        if (i > 0) {
                                            int i2 = i / 100;
                                            int i3 = i % 100;
                                            if (i2 == ((int) (jCurrentTimeMillis2 / 86400000))) {
                                                C1315920kEt.LIZLLL = i3;
                                                C1315920kEt.LJ = i2;
                                            } else {
                                                C1315920kEt.LIZIZ();
                                            }
                                        } else {
                                            C1315920kEt.LIZIZ();
                                        }
                                    }
                                    int i4 = C1315920kEt.LIZLLL;
                                    if (iLIZLLL >= popupTimeConfig.getStartTime() && iLIZLLL <= popupTimeConfig.getEndTime() && i4 <= popupTimeConfig.getShowFreq()) {
                                        return true;
                                    }
                                } else {
                                    return true;
                                }
                            } else {
                                C1315920kEt.LIZ.getClass();
                                int iLIZLLL2 = C1315920kEt.LIZLLL(calendar2);
                                if (iLIZLLL2 >= popupTimeConfig.getStartTime() && iLIZLLL2 <= popupTimeConfig.getEndTime()) {
                                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                                    if (bottomTabAbility != null) {
                                        strCurrentShowTab = bottomTabAbility.currentShowTab();
                                    }
                                    if ((!Intrinsics.areEqual(strCurrentShowTab, "homepage_home") || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null || !iMFPageAbility.onFeedPage()) && showTeenDialogFrom == ShowTeenDialogFrom.AppForegroundTrigger) {
                                        return false;
                                    }
                                    return true;
                                }
                            }
                        } else {
                            C1315920kEt.LIZ.getClass();
                            int iLIZLLL3 = C1315920kEt.LIZLLL(calendar2);
                            if (iLIZLLL3 < popupTimeConfig.getStartTime() || iLIZLLL3 > popupTimeConfig.getEndTime()) {
                                return false;
                            }
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
