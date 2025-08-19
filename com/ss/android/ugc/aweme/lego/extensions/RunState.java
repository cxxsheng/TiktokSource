package com.ss.android.ugc.aweme.lego.extensions;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public final class RunState {
    public final AtomicInteger state = new AtomicInteger(0);

    public boolean changeToFinished() {
        return this.state.compareAndSet(1, 2);
    }

    public boolean changeToRunning() {
        return this.state.compareAndSet(0, 1);
    }

    public boolean isFinished() {
        if (this.state.get() == 2) {
            return true;
        }
        return false;
    }

    public boolean isRunning() {
        if (this.state.get() == 1) {
            return true;
        }
        return false;
    }

    public boolean isWaiting() {
        if (this.state.get() == 0) {
            return true;
        }
        return false;
    }
}
