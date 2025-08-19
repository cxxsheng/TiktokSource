package com.google.archivepatcher.applier;

import java.io.IOException;

/* loaded from: classes41.dex */
public class PatchFormatException extends IOException {
    public PatchFormatException(String str) {
        super(str);
    }

    public PatchFormatException(String str, Throwable th) {
        super(str);
        initCause(th);
    }
}
