package com.ttnet.org.chromium.base;

import java.io.FileInputStream;
import java.security.GeneralSecurityException;

/* loaded from: classes3.dex */
public class ByteArrayGenerator {
    public byte[] getBytes(int i) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream("/dev/urandom");
            try {
                byte[] bArr = new byte[i];
                if (i == fileInputStream2.read(bArr)) {
                    fileInputStream2.close();
                    return bArr;
                }
                throw new GeneralSecurityException("Not enough random data available");
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
