package com.ss.android.ugc.aweme.goldbooster.entrance.task;

import X.C1143920flT;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DowngradeEntranceTaskManager implements IEntranceTaskManager {
    public static volatile DowngradeEntranceTaskManager LIZ;

    public static DowngradeEntranceTaskManager LIZIZ() {
        if (LIZ == null) {
            synchronized (DowngradeEntranceTaskManager.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeEntranceTaskManager();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager
    public final boolean anchorBySelf(String str, String str2, JSONObject originEvent, Function2<? super String, ? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager
    public final String getTipsActivityName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager
    public final String getTipsBubbleName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager
    public final void updateTask(C1143920flT c1143920flT, String str) {
    }

    public static IEntranceTaskManager LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEntranceTaskManager.class, false);
        if (serviceFromMap != null) {
            return (IEntranceTaskManager) serviceFromMap;
        }
        return LIZIZ();
    }
}
