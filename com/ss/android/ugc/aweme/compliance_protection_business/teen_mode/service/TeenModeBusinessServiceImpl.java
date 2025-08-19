package com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service;

import android.os.SystemClock;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* loaded from: classes12.dex */
public final class TeenModeBusinessServiceImpl implements ITeenModeBusinessService {
    public static volatile TeenModeBusinessServiceImpl LIZJ;
    public Long LIZ;
    public ActivityStack.OnAppBackGroundListener LIZIZ;

    public static TeenModeBusinessServiceImpl LJ() {
        if (LIZJ == null) {
            synchronized (TeenModeBusinessServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new TeenModeBusinessServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService
    public final Long LIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService
    public final void LIZJ() {
        ActivityStack.removeAppBackGroundListener(this.LIZIZ);
        this.LIZIZ = null;
        this.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService
    public final boolean isTeenModeOn() {
        return ComplianceServiceProvider.teenModeService().isTeenModeON();
    }

    public static ITeenModeBusinessService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenModeBusinessService.class, false);
        if (serviceFromMap != null) {
            return (ITeenModeBusinessService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService
    public final void LIZIZ() {
        if (this.LIZIZ != null) {
            return;
        }
        this.LIZ = Long.valueOf(SystemClock.elapsedRealtime());
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.03Az
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                this.a.LIZ = Long.valueOf(SystemClock.elapsedRealtime());
            }
        };
        this.LIZIZ = onAppBackGroundListener;
        ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
    }
}
