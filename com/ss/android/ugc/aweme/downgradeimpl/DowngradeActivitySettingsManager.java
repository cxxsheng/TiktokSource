package com.ss.android.ugc.aweme.downgradeimpl;

import X.InterfaceC1138870fdK;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.activity.IActivitySettingsManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DowngradeActivitySettingsManager implements IActivitySettingsManager {
    public static volatile DowngradeActivitySettingsManager LIZ;

    public static DowngradeActivitySettingsManager LIZJ() {
        if (LIZ == null) {
            synchronized (DowngradeActivitySettingsManager.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeActivitySettingsManager();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.activity.IActivitySettingsManager
    public final void LIZ(InterfaceC1138870fdK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.activity.IActivitySettingsManager
    public final void fetch() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.activity.IActivitySettingsManager
    public final void getSettings() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.activity.IActivitySettingsManager
    public final void start() {
    }

    public static IActivitySettingsManager LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IActivitySettingsManager.class, false);
        if (serviceFromMap != null) {
            return (IActivitySettingsManager) serviceFromMap;
        }
        return LIZJ();
    }
}
