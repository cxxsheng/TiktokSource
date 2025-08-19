package com.bytedance.nita.exception;

import X.C1F6X;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes28.dex */
public final class NitaViewNotFindException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public NitaViewNotFindException(String str) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        sb.append(" Nitaview is not find,  all nitas are ");
        synchronized (C1F6X.LIZIZ) {
            string = C1F6X.LIZ.keySet().toString();
        }
        sb.append(string);
        sb.append(" please add NitaView at First");
        super(StringBuilderCache.release(sb));
    }
}
