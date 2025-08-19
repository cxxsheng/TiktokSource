package com.lynx.tasm;

import com.lynx.tasm.base.LLog;

/* loaded from: classes26.dex */
public final class LynxWhiteBoard {
    public long mPtr;

    private native long nativeCreate();

    private native void nativeDestroy(long j);

    public long getPtr() {
        return this.mPtr;
    }

    public void destroy() {
        long j = this.mPtr;
        if (j != 0) {
            nativeDestroy(j);
            this.mPtr = 0L;
        }
    }

    public LynxWhiteBoard() {
        if (LynxEnv.inst().isNativeLibraryLoaded()) {
            this.mPtr = nativeCreate();
        } else {
            LLog.e("LynxWhiteBoard", "LynxWhiteBoard create failed, since LynxEnv init failed.");
        }
    }
}
