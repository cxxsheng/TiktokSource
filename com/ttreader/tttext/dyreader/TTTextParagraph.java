package com.ttreader.tttext.dyreader;

import java.util.ArrayList;

/* loaded from: classes49.dex */
public class TTTextParagraph {
    public final TTLayoutConfig LIZ;
    public final long LIZIZ;

    public native long CreateInstance();

    public native void DestroyInstance(long j);

    public native void UpdateParagraph(long j, byte[] bArr);

    public final void finalize() throws Throwable {
        super.finalize();
        long j = this.LIZIZ;
        if (j != 0) {
            DestroyInstance(j);
        }
    }

    public TTTextParagraph() {
        new ArrayList();
        this.LIZIZ = 0L;
        this.LIZIZ = CreateInstance();
        this.LIZ = new TTLayoutConfig();
        new Object() { // from class: X.1HuE
        };
    }
}
