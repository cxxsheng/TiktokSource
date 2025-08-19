package com.bytedance.android.livesdkapi.roomplayer;

/* loaded from: classes16.dex */
public final class PlayerError {
    public final int LIZ;
    public final String LIZIZ;

    public final int getErrorCode() {
        return this.LIZ;
    }

    public final String getErrorMsg() {
        return this.LIZIZ;
    }

    public PlayerError(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
