package com.tt.miniapp.audio;

/* loaded from: classes30.dex */
public enum RecordState {
    IDLE(1),
    START(2),
    PAUSE(3),
    STOP(4);

    public final int state;

    public final int getState() {
        return this.state;
    }

    RecordState(int i) {
        this.state = i;
    }
}
