package com.bytedance.bdp.bdpbase.util;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public class TmpBufPool {
    public static final AtomicReference<byte[]> LIZ = new AtomicReference<>(new byte[8192]);
    public static final AtomicReference<char[]> LIZIZ = new AtomicReference<>(new char[2048]);

    public static void recycleBytes(byte[] bArr) {
        if (bArr != null && bArr.length <= 8192) {
            LIZ.set(bArr);
        }
    }

    public static void recycleChars(char[] cArr) {
        if (cArr != null && cArr.length <= 2048) {
            LIZIZ.set(cArr);
        }
    }

    public static byte[] obtainBytes(int i) {
        byte[] andSet = LIZ.getAndSet(null);
        if (andSet == null || andSet.length < i) {
            return new byte[i];
        }
        return andSet;
    }

    public static char[] obtainChars(int i) {
        char[] andSet = LIZIZ.getAndSet(null);
        if (andSet == null || andSet.length < i) {
            return new char[i];
        }
        return andSet;
    }
}
