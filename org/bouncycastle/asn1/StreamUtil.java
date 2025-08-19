package org.bouncycastle.asn1;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* loaded from: classes41.dex */
public class StreamUtil {
    public static final long MAX_MEMORY = Runtime.getRuntime().maxMemory();

    public static int calculateBodyLength(int i) {
        int i2 = 1;
        if (i > 127) {
            int i3 = 1;
            while (true) {
                i >>>= 8;
                if (i == 0) {
                    break;
                }
                i3++;
            }
            for (int i4 = (i3 - 1) * 8; i4 >= 0; i4 -= 8) {
                i2++;
            }
        }
        return i2;
    }

    public static int calculateTagLength(int i) {
        if (i < 31) {
            return 1;
        }
        if (i < 128) {
            return 2;
        }
        int i2 = 4;
        do {
            i >>= 7;
            i2--;
        } while (i > 127);
        return 1 + (5 - i2);
    }

    public static int findLimit(InputStream inputStream) throws IOException {
        if (inputStream instanceof LimitedInputStream) {
            return ((LimitedInputStream) inputStream).getLimit();
        }
        if (inputStream instanceof ASN1InputStream) {
            return ((ASN1InputStream) inputStream).getLimit();
        }
        if (inputStream instanceof ByteArrayInputStream) {
            return ((ByteArrayInputStream) inputStream).available();
        }
        if (inputStream instanceof FileInputStream) {
            try {
                FileChannel channel = ((FileInputStream) inputStream).getChannel();
                if (channel != null) {
                    long size = channel.size();
                    if (size < 2147483647L) {
                        return (int) size;
                    }
                }
            } catch (IOException unused) {
            }
        }
        long j = MAX_MEMORY;
        return j > 2147483647L ? UserPublishActiveness.INVALID_VALUE : (int) j;
    }
}
