package com.ss.android.ugc.aweme.requesttask.idle;

import X.C018B;
import X.C364001Mt;
import com.aweme.storage.DeepCleanManager;
import com.bytedance.geckox.IGeckoLowStorageConfig;
import com.bytedance.geckox.model.Resources;
import com.ss.android.ugc.aweme.experiment.GeckoSensitiveBlockList;
import com.ss.android.ugc.aweme.experiment.MemSensitiveOptAB;
import com.ss.android.ugc.aweme.experiment.StorageExtremeLowConfig;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import java.util.Map;

/* loaded from: classes.dex */
public class GeckoLowStorageConfigDefault implements IGeckoLowStorageConfig {
    public static int mLowStorageThreshold = 1024;
    public static int mLowStorageThreshold2G = 2048;
    public static int mLowStorageThreshold5G = 5120;

    @Override // com.bytedance.geckox.IGeckoLowStorageConfig
    public Map<String, Resources> getLowStorageWhiteList() {
        return C364001Mt.LIZ();
    }

    public boolean extremeLowStorageEnable() {
        return ((Boolean) StorageExtremeLowConfig.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.geckox.IGeckoLowStorageConfig
    public int getLowStorageAvailable() {
        if (DeepCleanManager.LIZ() || C018B.LIZ) {
            int i = mLowStorageThreshold5G;
            return i * 100;
        }
        return mLowStorageThreshold5G;
    }

    @Override // com.bytedance.geckox.IGeckoLowStorageConfig
    public int getSensitiveStorageAvailable() {
        if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
            return 0;
        }
        if (GeckoSensitiveBlockList.LIZ() == null) {
            return -1;
        }
        return GeckoSensitiveBlockList.LIZ().intValue();
    }

    @Override // com.bytedance.geckox.IGeckoLowStorageConfig
    public Map<String, Resources> getSensitiveStorageBlockList() {
        if (!((Boolean) MemSensitiveOptAB.LIZ.getValue()).booleanValue()) {
            return null;
        }
        return C364001Mt.LIZIZ();
    }
}
