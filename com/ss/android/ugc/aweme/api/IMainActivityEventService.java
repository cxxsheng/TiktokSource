package com.ss.android.ugc.aweme.api;

import X.C1259670imA;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.service.DefaultEventImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public interface IMainActivityEventService {
    public static final C1259670imA LIZ = C1259670imA.LIZ;

    void LIZ();

    void LIZIZ();

    void LIZJ();

    /* renamed from: com.ss.android.ugc.aweme.api.IMainActivityEventService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static IMainActivityEventService get() {
            IMainActivityEventService iMainActivityEventServiceLIZLLL;
            IMainActivityEventService.LIZ.getClass();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainActivityEventService.class, false);
            if (serviceFromMap != null) {
                iMainActivityEventServiceLIZLLL = (IMainActivityEventService) serviceFromMap;
            } else {
                iMainActivityEventServiceLIZLLL = DefaultEventImpl.LIZLLL();
            }
            Intrinsics.checkNotNullExpressionValue(iMainActivityEventServiceLIZLLL, "getService(...)");
            return iMainActivityEventServiceLIZLLL;
        }
    }
}
