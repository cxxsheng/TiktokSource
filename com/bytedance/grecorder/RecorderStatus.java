package com.bytedance.grecorder;

/* loaded from: classes30.dex */
public enum RecorderStatus {
    STARTED,
    STOPPING,
    STOPPED;

    public boolean isStarted() {
        if (this == STARTED) {
            return true;
        }
        return false;
    }

    public boolean isStopped() {
        if (this == STOPPED) {
            return true;
        }
        return false;
    }

    public boolean isStopping() {
        if (this == STOPPING) {
            return true;
        }
        return false;
    }
}
