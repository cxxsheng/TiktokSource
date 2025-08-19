package com.ss.android.ugc.aweme.store;

import X.C1052850dOa;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes21.dex */
public final class TaskRecord {
    public final int LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final C1052850dOa LIZLLL;
    public volatile int LJ;

    public final void LIZ(int i) {
        if (i > this.LJ && this.LJ != 2 && this.LJ != 5 && this.LJ != 6) {
            this.LJ = i;
        }
    }

    public TaskRecord(Aweme aweme, int i, String str, C1052850dOa c1052850dOa) {
        this.LIZIZ = aweme;
        this.LIZ = i;
        this.LIZLLL = c1052850dOa;
        this.LIZJ = str;
    }
}
