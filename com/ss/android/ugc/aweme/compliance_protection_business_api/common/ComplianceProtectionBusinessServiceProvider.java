package com.ss.android.ugc.aweme.compliance_protection_business_api.common;

import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business_api.parental_platform.service.IParentalPlatformBusinessService;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenModeBusinessServiceEmptyImpl;

/* loaded from: classes22.dex */
public final class ComplianceProtectionBusinessServiceProvider {
    public static final ComplianceProtectionBusinessServiceProvider LIZ = new ComplianceProtectionBusinessServiceProvider();
    public static ITeenModeBusinessService LIZIZ;
    public static IParentalPlatformBusinessService LIZJ;

    public final ITeenModeBusinessService getTeenModeBusinessService() {
        ITeenModeBusinessService iTeenModeBusinessServiceLIZLLL = LIZIZ;
        if (iTeenModeBusinessServiceLIZLLL == null) {
            iTeenModeBusinessServiceLIZLLL = TeenModeBusinessServiceImpl.LIZLLL();
        }
        LIZIZ = iTeenModeBusinessServiceLIZLLL;
        if (iTeenModeBusinessServiceLIZLLL == null) {
            return new TeenModeBusinessServiceEmptyImpl();
        }
        return iTeenModeBusinessServiceLIZLLL;
    }
}
