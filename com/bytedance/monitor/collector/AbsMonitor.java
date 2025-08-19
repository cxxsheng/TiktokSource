package com.bytedance.monitor.collector;

import X.C1284900jQr;
import X.C1286230jT0;
import android.util.Pair;

/* loaded from: classes21.dex */
public abstract class AbsMonitor {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public volatile boolean LIZLLL;
    public final C1284900jQr LJ;

    public void LIZ() {
        this.LIZIZ = -1;
    }

    public Pair<String, ?> LIZIZ() {
        return null;
    }

    public Pair<String, ?> LIZJ(long j, long j2) {
        return null;
    }

    public void LIZLLL(long j, long j2, long j3) {
    }

    public void LJFF() {
        this.LIZIZ = 1;
    }

    public void LJI() {
        this.LIZLLL = false;
    }

    public abstract void LJII(int i);

    public void LJ() {
        if (this.LIZIZ >= 0) {
            this.LIZIZ = 2;
            return;
        }
        throw new IllegalStateException("collector has destroyed, can not start.");
    }

    public AbsMonitor(int i, String str) {
        this.LIZ = str;
        this.LIZJ = i;
        PerfMonitorManager.getInstance().addCollector(this);
        this.LJ = C1286230jT0.LIZ;
    }
}
