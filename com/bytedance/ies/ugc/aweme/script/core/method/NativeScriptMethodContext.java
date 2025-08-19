package com.bytedance.ies.ugc.aweme.script.core.method;

/* loaded from: classes32.dex */
public final class NativeScriptMethodContext {
    public volatile long LIZ = init();

    private final native long init();

    private final native void release(long j);

    public final void finalize() {
        synchronized (this) {
            if (this.LIZ != 0) {
                release(this.LIZ);
                this.LIZ = 0L;
            }
        }
    }
}
