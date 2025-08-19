package com.ss.android.ugc.aweme.services;

import X.AbstractC2248521Csp;
import X.C14YV;
import X.C1786450wTo;
import X.C19A2;
import X.C19WC;
import Y.AContinuationS688S0100000_44;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.service.AwemeSettingsMainService;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AwemeSettingsMainServiceAwemeSettingsMainServiceImpl implements AwemeSettingsMainService {
    public static volatile AwemeSettingsMainServiceAwemeSettingsMainServiceImpl singletonServiceImplInstanceOfSPI;

    public static AwemeSettingsMainServiceAwemeSettingsMainServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (AwemeSettingsMainServiceAwemeSettingsMainServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new AwemeSettingsMainServiceAwemeSettingsMainServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.service.AwemeSettingsMainService
    public C14YV getCommonSettingsWatcher() {
        AbstractC2248521Csp abstractC2248521Csp = AbstractC2248521Csp.getInstance();
        Intrinsics.checkNotNullExpressionValue(abstractC2248521Csp, "getInstance(...)");
        return abstractC2248521Csp;
    }

    public static AwemeSettingsMainService createAwemeSettingsMainServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AwemeSettingsMainService.class, z);
        if (serviceFromMap != null) {
            return (AwemeSettingsMainService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.service.AwemeSettingsMainService
    public void updateSettings(AwemeSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        List<String> list = C19A2.LIZ;
        try {
            String[] strArr = (String[]) SettingsManager.getInstance().getValue("aweme_ad_link_priority", String[].class);
            if (strArr != null) {
                List<String> listAsList = Arrays.asList(strArr);
                if (listAsList != null && (!listAsList.isEmpty())) {
                    C19A2.LIZ = listAsList;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.awe2", "gadlinpri2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.service.AwemeSettingsMainService
    public void updateFlowDataSettings(AwemeSettings settings) {
        Task taskLIZ;
        Intrinsics.checkNotNullParameter(settings, "settings");
        settings.getClass();
        try {
            AwemeSettings.FreeFlowCard freeFlowCard = (AwemeSettings.FreeFlowCard) SettingsManager.getInstance().getValue("free_flow_card", AwemeSettings.FreeFlowCard.class);
            if (freeFlowCard != null) {
                C19WC c19wcLIZ = C19WC.LIZ();
                c19wcLIZ.getClass();
                c19wcLIZ.LIZIZ = freeFlowCard.dialogType;
                String str = freeFlowCard.dialogUrl;
                if (TextUtils.isEmpty(str)) {
                    c19wcLIZ.LIZ = "";
                    c19wcLIZ.LIZJ = true;
                } else {
                    c19wcLIZ.LIZ = str;
                    c19wcLIZ.LIZJ = true;
                }
                TextUtils.isEmpty(freeFlowCard.settingsTitle);
                TextUtils.isEmpty(freeFlowCard.settingsUrl);
                String str2 = freeFlowCard.dialogTitle;
                if (!TextUtils.isEmpty(str2) && str2.length() > 20) {
                    str2.substring(0, 20);
                }
                String str3 = freeFlowCard.dialogContent;
                if (!TextUtils.isEmpty(str3)) {
                    int i = c19wcLIZ.LIZIZ;
                    if (i == 0) {
                        if (str3.length() > 12) {
                            str3.substring(0, 12);
                        }
                    } else if (i == 1 && str3.length() > 8) {
                        str3.substring(0, 8);
                    }
                }
                if (NetworkStateManager.getInstance().LIZJ()) {
                    taskLIZ = C1786450wTo.LJ().LIZ(0);
                } else {
                    if (NetworkStateManager.getInstance().LIZ()) {
                        taskLIZ = C1786450wTo.LJ().LIZ(1);
                    }
                    C19WC.LIZIZ();
                }
                if (taskLIZ != null) {
                    taskLIZ.continueWith(new AContinuationS688S0100000_44(c19wcLIZ, 8));
                    return;
                }
                C19WC.LIZIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.awe2", "gfre3flo1car", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
