package com.bytedance.android.livesdkapi.eventbus;

/* loaded from: classes25.dex */
public class LiveRealStartEvent {
    public final int LIZ;
    public final int LIZIZ;
    public String mEnterFrom;

    public final boolean LIZ() {
        if (this.LIZ == 3 && this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        int i = this.LIZ;
        if (i != 1 && i != 2) {
            return LIZ();
        }
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public LiveRealStartEvent(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.mEnterFrom = str;
    }
}
