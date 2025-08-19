package com.bytedance.android.ug.expore;

import X.C1121640fBX;
import X.C1121650fBY;
import X.C561410LtI;
import X.InterfaceC1121660fBZ;
import com.bytedance.android.ug.expore.lowmau.BackTaskPriorityFrequencyManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.IBackTaskService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BackTaskServiceImpl implements IBackTaskService {
    public static volatile BackTaskServiceImpl LIZ;

    public static BackTaskServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (BackTaskServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new BackTaskServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IBackTaskService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBackTaskService.class, false);
        if (serviceFromMap != null) {
            return (IBackTaskService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.example.ug.explore.api.IBackTaskService
    public final void LIZ(InterfaceC1121660fBZ task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ((ArrayList) C1121640fBX.LIZ).add(task);
    }

    @Override // com.example.ug.explore.api.IBackTaskService
    public final boolean LIZIZ(String key) {
        boolean zLJ;
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = BackTaskPriorityFrequencyManager.LIZ;
        Keva keva = (Keva) BackTaskPriorityFrequencyManager.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("Low_task_seven_day_key");
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        C561410LtI c561410LtILIZJ = DateUtils.LIZJ();
        long j2 = DateUtils.LIZ(6).LIZ;
        if (j <= c561410LtILIZJ.LIZIZ && j2 <= j) {
            return false;
        }
        if (Intrinsics.areEqual(key, "IncentiveBackTask")) {
            zLJ = C1121650fBY.LIZ().LIZJ();
        } else {
            if (!Intrinsics.areEqual(key, "PushPermissionBarTask")) {
                return false;
            }
            zLJ = C1121650fBY.LIZ().LJ();
        }
        if (zLJ) {
            return true;
        }
        return false;
    }
}
