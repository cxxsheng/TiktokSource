package com.bytedance.apm.trace;

import X.C1286050jSi;

/* loaded from: classes21.dex */
public final class PageLoadTrace {
    public C1286050jSi LIZ;
    public final String LIZIZ;
    public final int LIZJ = 1;

    public void startTrace() {
        String str;
        if (this.LIZJ == 1) {
            str = "activity";
        } else {
            str = "fragment";
        }
        C1286050jSi c1286050jSi = new C1286050jSi("page_load_trace", str);
        this.LIZ = c1286050jSi;
        c1286050jSi.LIZ = System.currentTimeMillis();
    }

    public PageLoadTrace(String str) {
        this.LIZIZ = str;
    }

    public void endSpan(String str) {
        C1286050jSi c1286050jSi = this.LIZ;
        if (c1286050jSi != null) {
            c1286050jSi.LIZ("", str);
        }
    }

    public void startSpan(String str) {
        C1286050jSi c1286050jSi = this.LIZ;
        if (c1286050jSi != null) {
            c1286050jSi.LIZLLL("", str);
        }
    }

    public void endTrace(int i, long j) {
        C1286050jSi c1286050jSi = this.LIZ;
        if (c1286050jSi != null) {
            c1286050jSi.LIZIZ(i, j, this.LIZIZ);
        }
    }
}
