package com.hihonor.mcs.media.datacenter.livephoto;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes8.dex */
public final class NumberExt {
    public static byte[] toByteArray(int i, ByteOrder byteOrder) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(byteOrder);
        byteBufferOrder.putInt(i);
        return byteBufferOrder.array();
    }

    public static int byteArrayToInt(byte[] bArr, boolean z) {
        int i = 0;
        if (bArr == 0 || bArr.length > 4) {
            return 0;
        }
        int length = bArr.length;
        if (!z) {
            for (int i2 = bArr[length - 1]; i2 >= 0; i2--) {
                i = (i << 8) | (bArr[i2] & 255);
            }
            return i;
        }
        int length2 = bArr.length;
        int i3 = 0;
        while (i < length2) {
            i3 = (i3 << 8) | (bArr[i] & 255);
            i++;
        }
        return i3;
    }
}
