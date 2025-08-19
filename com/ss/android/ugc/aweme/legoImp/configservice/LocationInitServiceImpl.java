package com.ss.android.ugc.aweme.legoImp.configservice;

import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.InitLocationTask;
import com.ss.android.ugc.aweme.location.ILocationInitService;
import com.ss.android.ugc.aweme.location.LocationInitializer;

/* loaded from: classes21.dex */
public class LocationInitServiceImpl implements ILocationInitService {
    public static volatile LocationInitServiceImpl LIZ;

    public static LocationInitServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LocationInitServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LocationInitServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.location.ILocationInitService
    public final String LIZ(boolean z) {
        Boolean bool = LocationInitializer.LIZJ.get();
        if (bool != null && bool.booleanValue()) {
            return "already_trigger_getting_instance";
        }
        return InitLocationTask.a.LIZ(z);
    }
}
