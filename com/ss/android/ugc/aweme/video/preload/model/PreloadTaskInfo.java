package com.ss.android.ugc.aweme.video.preload.model;

import X.C13RX;
import X.InterfaceC20069313Xs;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public final class PreloadTaskInfo {
    public final long LIZ;
    public final Priority LIZIZ;
    public final C13RX LIZJ;
    public final InterfaceC20069313Xs LIZLLL;

    public enum Priority {
        PRELOAD_TASK_PRIORITY_DEFAULT,
        PRELOAD_TASK_PRIORITY_HIGH,
        PRELOAD_TASK_PRIORITY_LOW
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadTaskInfo{mSize=");
        sb.append(this.LIZ);
        sb.append(", mPriority=");
        sb.append(this.LIZIZ);
        sb.append(", mType=");
        sb.append(this.LIZJ);
        sb.append(", mListener=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public PreloadTaskInfo(long j, Priority priority, C13RX c13rx, InterfaceC20069313Xs interfaceC20069313Xs) {
        this.LIZIZ = Priority.PRELOAD_TASK_PRIORITY_DEFAULT;
        this.LIZ = j;
        this.LIZIZ = priority;
        this.LIZJ = c13rx;
        this.LIZLLL = interfaceC20069313Xs;
    }
}
