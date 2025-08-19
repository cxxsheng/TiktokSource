package com.ss.android.ugc.aweme.pad_api.multi_screen.ec;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.ec.ECSplitService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public interface IECSplitService {
    public static final Companion LIZ = Companion.$$INSTANCE;

    int LIZ();

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IECSplitService getInstance() {
            IECSplitService iECSplitServiceLIZIZ;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECSplitService.class, false);
            if (serviceFromMap != null) {
                iECSplitServiceLIZIZ = (IECSplitService) serviceFromMap;
            } else {
                iECSplitServiceLIZIZ = ECSplitService.LIZIZ();
            }
            Intrinsics.checkNotNullExpressionValue(iECSplitServiceLIZIZ, "getService(...)");
            return iECSplitServiceLIZIZ;
        }
    }
}
