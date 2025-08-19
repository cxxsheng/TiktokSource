package com.ss.android.ugc.aweme.memories.data.pastmemory;

import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import java.io.Serializable;

/* loaded from: classes10.dex */
public final class LaunchMemoriesListConfig implements Serializable {
    public int enterFrom = 1;
    public int initialIndex;
    public boolean multiSelectionMode;
    public LaunchConfig playerConfig;

    public final int getEnterFrom() {
        return this.enterFrom;
    }

    public final int getInitialIndex() {
        return this.initialIndex;
    }

    public final boolean getMultiSelectionMode() {
        return this.multiSelectionMode;
    }

    public final LaunchConfig getPlayerConfig() {
        return this.playerConfig;
    }

    public final void setEnterFrom(int i) {
        this.enterFrom = i;
    }

    public final void setInitialIndex(int i) {
        this.initialIndex = i;
    }

    public final void setMultiSelectionMode(boolean z) {
        this.multiSelectionMode = z;
    }

    public final void setPlayerConfig(LaunchConfig launchConfig) {
        this.playerConfig = launchConfig;
    }
}
