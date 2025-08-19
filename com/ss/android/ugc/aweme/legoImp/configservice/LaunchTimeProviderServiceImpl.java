package com.ss.android.ugc.aweme.legoImp.configservice;

import X.C997103oM;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.location.ILaunchTimeProviderService;

/* loaded from: classes21.dex */
public class LaunchTimeProviderServiceImpl implements ILaunchTimeProviderService {
    public static volatile LaunchTimeProviderServiceImpl LIZ;

    public static LaunchTimeProviderServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LaunchTimeProviderServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LaunchTimeProviderServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.location.ILaunchTimeProviderService
    public final long getLaunchTime() {
        return C997103oM.LIZ.LJIIIIZZ;
    }

    public static ILaunchTimeProviderService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILaunchTimeProviderService.class, false);
        if (serviceFromMap != null) {
            return (ILaunchTimeProviderService) serviceFromMap;
        }
        return LIZIZ();
    }
}
