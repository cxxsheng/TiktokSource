package com.bytedance.frameworks.baselib.network;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes32.dex */
public final class TTDelayStateManager {
    public static volatile AppStartState LIZ = AppStartState.NormalStart;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicLong LIZJ = new AtomicLong(0);
    public static final AtomicLong LIZLLL = new AtomicLong(0);
    public static final AtomicLong LJ = new AtomicLong(0);
    public static final AtomicLong LJFF = new AtomicLong(0);

    public enum AppStartState {
        NormalStart(-1),
        ColdStart(0),
        HotStart(1),
        WarmStart(2);

        public final int state;

        public int getValue() {
            return this.state;
        }

        AppStartState(int i) {
            this.state = i;
        }
    }
}
