package com.bytedance.android.livesdk.utils.ntp;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class SntpClient {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;

    public static class InvalidServerReplyException extends Exception {
        public InvalidServerReplyException(String str) {
            super(str);
        }
    }

    public static long LIZIZ(int i, byte[] bArr) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & 128) == 128) {
            i2 = (i2 & NitaOptAB.OPEN_ALL) + 128;
        }
        if ((i3 & 128) == 128) {
            i3 = (i3 & NitaOptAB.OPEN_ALL) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & NitaOptAB.OPEN_ALL) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & NitaOptAB.OPEN_ALL) + 128;
        }
        return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
    }

    public static long LIZJ(int i, byte[] bArr) {
        long jLIZIZ = LIZIZ(i, bArr);
        long jLIZIZ2 = LIZIZ(i + 4, bArr);
        if (jLIZIZ == 0 && jLIZIZ2 == 0) {
            return 0L;
        }
        return ((jLIZIZ - 2208988800L) * 1000) + ((jLIZIZ2 * 1000) / 4294967296L);
    }

    public static void LIZLLL(long j, byte[] bArr) {
        if (j == 0) {
            Arrays.fill(bArr, 40, 48, (byte) 0);
            return;
        }
        long j2 = j / 1000;
        long j3 = j - (j2 * 1000);
        long j4 = j2 + 2208988800L;
        bArr[40] = (byte) (j4 >> 24);
        bArr[41] = (byte) (j4 >> 16);
        bArr[42] = (byte) (j4 >> 8);
        bArr[43] = (byte) (j4 >> 0);
        long j5 = (j3 * 4294967296L) / 1000;
        bArr[44] = (byte) (j5 >> 24);
        bArr[45] = (byte) (j5 >> 16);
        bArr[46] = (byte) (j5 >> 8);
        bArr[47] = (byte) (Math.random() * 255.0d);
    }

    public static void LIZ(byte b, byte b2, int i, long j) throws InvalidServerReplyException {
        if (b != 3) {
            if (b2 != 4 && b2 != 5) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("untrusted mode: ");
                sb.append((int) b2);
                throw new InvalidServerReplyException(StringBuilderCache.release(sb));
            }
            if (i != 0 && i <= 15) {
                if (j != 0) {
                    return;
                } else {
                    throw new InvalidServerReplyException("zero transmitTime");
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("untrusted stratum: ");
                sb2.append(i);
                throw new InvalidServerReplyException(StringBuilderCache.release(sb2));
            }
        }
        throw new InvalidServerReplyException("unsynchronized server");
    }
}
