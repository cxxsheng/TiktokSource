package com.bytedance.ug.sdk.luckydog.api.task;

import com.bytedance.ug.sdk.luckydog.api.depend.container.model.ActionCheckModel;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import java.util.Map;

/* loaded from: classes37.dex */
public final class LuckyDogTaskManager {
    public static final LuckyDogTaskManager INSTANCE = new LuckyDogTaskManager();

    public static ActionCheckModel LIZ() {
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl != null) {
            return luckyDogTaskImpl.getLastCheckRecord();
        }
        return null;
    }

    public final void init() {
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl != null) {
            luckyDogTaskImpl.init();
        }
    }

    public final void updateDuration(int i, int i2, Map<String, Integer> map, boolean z) {
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl != null) {
            luckyDogTaskImpl.updateDuration(i, i2, map, z);
        }
    }
}
