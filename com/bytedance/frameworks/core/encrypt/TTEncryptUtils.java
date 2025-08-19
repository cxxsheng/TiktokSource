package com.bytedance.frameworks.core.encrypt;

import com.bytedance.frameworks.encryptor.EncryptorUtil;

/* loaded from: classes21.dex */
public class TTEncryptUtils {
    public static volatile boolean sUseNewEncrypt = true;

    public static byte[] encrypt(byte[] bArr, int i) {
        return EncryptorUtil.LIZ(bArr, i);
    }
}
