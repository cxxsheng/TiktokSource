package com.hihonor.mcs.media.datacenter.livephoto;

import java.util.Arrays;

/* loaded from: classes41.dex */
public class MpfParser {
    public static boolean isMpfSection(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return false;
        }
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        return Arrays.equals(bArr2, Constants.IDENTIFIER_MPF_BYTE_ARRAY);
    }

    public static MpfInfo parseFromBuffer(byte[] bArr) {
        if (!isMpfSection(bArr)) {
            return null;
        }
        MpfInfo mpfInfo = new MpfInfo();
        mpfInfo.setData(bArr);
        return mpfInfo;
    }
}
