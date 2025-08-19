package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum MuteState {
    MUTE_STATE_OFF(0),
    MUTE_STATE_ON(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == MUTE_STATE_ON) {
            return "kMuteStateOn";
        }
        return "kMuteStateOff";
    }

    public static MuteState fromId(int i) {
        for (MuteState muteState : values()) {
            if (muteState.value() == i) {
                return muteState;
            }
        }
        return null;
    }

    MuteState(int i) {
        this.value = i;
    }
}
