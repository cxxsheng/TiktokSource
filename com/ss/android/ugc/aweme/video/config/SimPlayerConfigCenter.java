package com.ss.android.ugc.aweme.video.config;

import X.C13U6;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;

/* loaded from: classes36.dex */
public class SimPlayerConfigCenter {
    public IPlayerExperiment LIZ;
    public ISimPlayerConfig LIZIZ;

    public static SimPlayerConfigCenter instance() {
        return C13U6.LIZ;
    }

    public final IPlayerExperiment LIZ() {
        IPlayerExperiment iPlayerExperiment = this.LIZ;
        if (iPlayerExperiment == null) {
            return (IPlayerExperiment) InjectedConfigManager.getConfig(IPlayerExperiment.class);
        }
        return iPlayerExperiment;
    }

    public ISimPlayerConfig playerConfig() {
        if (this.LIZIZ == null) {
            this.LIZIZ = (ISimPlayerConfig) InjectedConfigManager.getConfig(ISimPlayerConfig.class);
        }
        return this.LIZIZ;
    }
}
