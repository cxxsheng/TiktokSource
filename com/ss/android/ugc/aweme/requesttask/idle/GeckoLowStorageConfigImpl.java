package com.ss.android.ugc.aweme.requesttask.idle;

import X.C018B;
import X.C364001Mt;
import com.aweme.storage.DeepCleanManager;
import com.bytedance.geckox.IGeckoLowStorageConfig;
import com.bytedance.geckox.model.Resources;
import com.ss.android.ugc.aweme.experiment.GeckoSensitiveBlockList;
import com.ss.android.ugc.aweme.experiment.MemSensitiveOptAB;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import java.util.Map;

/* loaded from: classes.dex */
public class GeckoLowStorageConfigImpl implements IGeckoLowStorageConfig {
    public static volatile GeckoLowStorageConfigImpl LIZ;

    public static GeckoLowStorageConfigImpl LIZ() {
        if (LIZ == null) {
            synchronized (GeckoLowStorageConfigImpl.class) {
                if (LIZ == null) {
                    LIZ = new GeckoLowStorageConfigImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.geckox.IGeckoLowStorageConfig
    public final Map<String, Resources> getLowStorageWhiteList() {
        return C364001Mt.LIZ();
    }

    @Override // com.bytedance.geckox.IGeckoLowStorageConfig
    public final int getLowStorageAvailable() {
        if (DeepCleanManager.LIZ() || C018B.LIZ) {
            return 512000;
        }
        return 5120;
    }

    @Override // com.bytedance.geckox.IGeckoLowStorageConfig
    public final int getSensitiveStorageAvailable() {
        if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
            return 0;
        }
        if (GeckoSensitiveBlockList.LIZ() == null) {
            return -1;
        }
        return GeckoSensitiveBlockList.LIZ().intValue();
    }

    @Override // com.bytedance.geckox.IGeckoLowStorageConfig
    public final Map<String, Resources> getSensitiveStorageBlockList() {
        if (!((Boolean) MemSensitiveOptAB.LIZ.getValue()).booleanValue()) {
            return null;
        }
        return C364001Mt.LIZIZ();
    }
}
