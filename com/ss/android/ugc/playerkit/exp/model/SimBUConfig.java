package com.ss.android.ugc.playerkit.exp.model;

/* loaded from: classes36.dex */
public final class SimBUConfig {
    public boolean asyncMode;
    public boolean psmv3;
    public int recyclerType;
    public int threadPoolInitStrategy;

    public final boolean getAsyncMode() {
        return this.asyncMode;
    }

    public final boolean getPsmv3() {
        return this.psmv3;
    }

    public final int getRecyclerType() {
        return this.recyclerType;
    }

    public final int getThreadPoolInitStrategy() {
        return this.threadPoolInitStrategy;
    }

    public final void setAsyncMode(boolean z) {
        this.asyncMode = z;
    }

    public final void setPsmv3(boolean z) {
        this.psmv3 = z;
    }

    public final void setRecyclerType(int i) {
        this.recyclerType = i;
    }

    public final void setThreadPoolInitStrategy(int i) {
        this.threadPoolInitStrategy = i;
    }
}
