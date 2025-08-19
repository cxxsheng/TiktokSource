package com.bytedance.common.jato.memory.gcblocker;

/* loaded from: classes49.dex */
public abstract class AbsGcBlocker {
    public boolean mDisabled;

    public abstract void requestBlockGc(long j);

    public abstract void setHeapLimit(boolean z, int i);

    public abstract void setMaxGcBlockDuration(int i);

    public abstract void startBlockGc(String str);

    public abstract void stopBlockGc(String str);

    public void setDisabled(boolean z) {
        this.mDisabled = z;
    }
}
