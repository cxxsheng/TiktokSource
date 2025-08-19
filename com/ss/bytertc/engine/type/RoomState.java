package com.ss.bytertc.engine.type;

/* loaded from: classes8.dex */
public enum RoomState {
    JOIN_SUCCESS(0),
    JOIN_FAILED(1),
    LEFT(2);

    public int value;

    public int value() {
        return this.value;
    }

    public static RoomState valueOf(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return LEFT;
            }
            return JOIN_FAILED;
        }
        return JOIN_SUCCESS;
    }

    RoomState(int i) {
        this.value = i;
    }
}
