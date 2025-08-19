package com.ss.android.anrmonitor;

import X.C187U;

/* loaded from: classes39.dex */
public class ANRError$$ {
    public final String LIZ;
    public final StackTraceElement[] LIZIZ;

    public class _Thread extends Throwable {
        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            setStackTrace(ANRError$$.this.LIZIZ);
            return this;
        }

        public _Thread(_Thread _thread, C187U c187u) {
            super(ANRError$$.this.LIZ, _thread);
        }
    }

    public ANRError$$(String str, StackTraceElement[] stackTraceElementArr) {
        this.LIZ = str;
        this.LIZIZ = stackTraceElementArr;
    }
}
