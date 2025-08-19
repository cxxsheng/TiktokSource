package org.bouncycastle.cms;

import java.io.IOException;

/* loaded from: classes41.dex */
public class CMSStreamException extends IOException {
    public final Throwable underlying;

    public CMSStreamException(String str) {
        super(str);
    }

    public CMSStreamException(String str, Throwable th) {
        super(str);
        this.underlying = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.underlying;
    }
}
