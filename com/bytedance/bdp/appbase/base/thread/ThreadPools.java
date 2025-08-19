package com.bytedance.bdp.appbase.base.thread;

import X.C1HC0;
import X.C1HC1;
import X.C2357781HBd;
import X.C2357801HBf;
import X.C2357951HBu;
import X.C2357981HBx;
import X.C2358001HBz;

/* loaded from: classes48.dex */
public class ThreadPools {

    public static final class JustHolder {
        public static final C2358001HBz LIZ = new Scheduler() { // from class: X.1HBz
            @Override // com.bytedance.bdp.appbase.base.thread.Scheduler
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        };
    }

    public static Scheduler backGround() {
        return C2357951HBu.LIZ;
    }

    public static Scheduler defaults() {
        return C2357981HBx.LIZ;
    }

    public static Scheduler just() {
        return JustHolder.LIZ;
    }

    public static Scheduler longIO() {
        return C2357781HBd.LIZ;
    }

    public static Scheduler single() {
        return C2357801HBf.LIZ;
    }

    public static Scheduler timer() {
        return C1HC0.LIZ;
    }

    public static Scheduler ui() {
        return C1HC1.LIZ;
    }

    static {
        new Object() { // from class: X.1HC4
        };
        new Object() { // from class: X.1HC8
        };
        new Object() { // from class: X.1HC3
        };
        new Object() { // from class: X.1HC5
        };
        new Object() { // from class: X.1HC2
        };
        new Object() { // from class: X.1HC6
        };
        new Object() { // from class: X.1HC7
        };
    }
}
