package com.huawei.hms.support.api.safetydetect.p017default;

import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* loaded from: classes3.dex */
public class o {
    public static byte[] a(int i) {
        try {
            EncryptUtil.setBouncycastleFlag(true);
            return EncryptUtil.generateSecureRandom(i);
        } catch (Exception unused) {
            return new byte[0];
        }
    }
}
