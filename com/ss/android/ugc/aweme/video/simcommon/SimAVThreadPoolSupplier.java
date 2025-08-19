package com.ss.android.ugc.aweme.video.simcommon;

import X.C20059413Tx;
import com.ss.android.ugc.aweme.simkit.ISimKitConfig;
import com.ss.android.ugc.aweme.simkit.api.AVThreadPoolSupplier;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import java.util.concurrent.ExecutorService;

/* loaded from: classes36.dex */
public class SimAVThreadPoolSupplier implements AVThreadPoolSupplier {
    @Override // com.ss.android.ugc.aweme.simkit.api.AVThreadPoolSupplier
    public ExecutorService get() {
        ISimKitConfig iSimKitConfig = (ISimKitConfig) InjectedConfigManager.getConfig(ISimKitConfig.class);
        if (iSimKitConfig != null && iSimKitConfig.getSimPlayerExperiment() != null && iSimKitConfig.getSimPlayerExperiment().PlayeAbEnableCustomizeThreadPoolExp() == 1) {
            return C20059413Tx.LIZLLL;
        }
        return null;
    }
}
