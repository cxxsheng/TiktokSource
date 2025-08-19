package com.ss.avframework.livestreamv2;

import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public class LiveStreamOption {
    public TEBundle mOpt;

    public void finalize() {
        release();
    }

    public TEBundle getOpt() {
        return this.mOpt;
    }

    public synchronized void release() {
        TEBundle tEBundle = this.mOpt;
        if (tEBundle != null) {
            tEBundle.release();
            this.mOpt = null;
        }
    }

    public LiveStreamOption(TEBundle tEBundle) {
        this.mOpt = tEBundle;
    }
}
