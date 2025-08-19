package com.ss.android.ugc.aweme.compliance_protection_business.parental_platform.service;

import android.app.Activity;
import com.ss.android.ugc.aweme.compliance_protection_business_api.parental_platform.service.IParentalPlatformBusinessService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ParentalPlatformBusinessServiceImpl implements IParentalPlatformBusinessService {
    public static volatile ParentalPlatformBusinessServiceImpl LIZ;

    public static ParentalPlatformBusinessServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ParentalPlatformBusinessServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ParentalPlatformBusinessServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance_protection_business_api.parental_platform.service.IParentalPlatformBusinessService
    public final void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
