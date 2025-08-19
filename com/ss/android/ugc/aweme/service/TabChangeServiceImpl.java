package com.ss.android.ugc.aweme.service;

import X.C0M1D;
import X.C1BQH;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TabChangeServiceImpl implements TabChangeService {
    public static volatile TabChangeServiceImpl LIZ;

    public static TabChangeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TabChangeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TabChangeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static TabChangeService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(TabChangeService.class, false);
        if (serviceFromMap != null) {
            return (TabChangeService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.TabChangeService
    public final C1BQH LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C0M1D.LIZ(activity);
    }
}
