package com.ss.android.ugc.aweme.downgradeimpl;

import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager;
import com.ss.android.ugc.aweme.share.command.Schema;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DowngradeNativeGoldTaskManagerImpl implements INativeGoldTaskManager {
    public static volatile DowngradeNativeGoldTaskManagerImpl LIZ;

    public static DowngradeNativeGoldTaskManagerImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DowngradeNativeGoldTaskManagerImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeNativeGoldTaskManagerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void awemeShareTaskBundleMark(Bundle sharePackageExtras, Bundle extras) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void awemeShareTaskBundleMark(Aweme aweme, Bundle extras, String str) {
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void feedProgressAsyncChange(Aweme aweme, Float f) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final String getTaskDoing(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void otherBusinessShareTaskStart(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void parseCommandSchema(Schema schema) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void setTaskDoing(String aid, String taskKey) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
    }

    public static INativeGoldTaskManager LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INativeGoldTaskManager.class, false);
        if (serviceFromMap != null) {
            return (INativeGoldTaskManager) serviceFromMap;
        }
        return LIZIZ();
    }
}
