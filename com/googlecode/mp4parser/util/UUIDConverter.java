package com.googlecode.mp4parser.util;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;

/* loaded from: classes41.dex */
public class UUIDConverter {
    public static UUID convert(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }

    public static byte[] convert(UUID uuid) {
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        byte[] bArr = new byte[16];
        int i = 0;
        do {
            bArr[i] = (byte) (mostSignificantBits >>> ((7 - i) * 8));
            i++;
        } while (i < 8);
        int i2 = 8;
        do {
            bArr[i2] = (byte) (leastSignificantBits >>> ((7 - i2) * 8));
            i2++;
        } while (i2 < 16);
        return bArr;
    }
}
