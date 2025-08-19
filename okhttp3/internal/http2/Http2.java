package okhttp3.internal.http2;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import okhttp3.internal.Util;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class Http2 {
    public static final ByteString CONNECTION_PREFACE = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    public static final String[] FRAME_NAMES = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] FLAGS = new String[64];
    public static final String[] BINARY = new String[256];

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = BINARY;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = Util.format("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = FLAGS;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strArr2[1]);
        sb.append("|PADDED");
        strArr2[9] = StringBuilderCache.release(sb);
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i3 = 0;
        do {
            int i4 = iArr2[i3];
            int i5 = iArr[0];
            String[] strArr3 = FLAGS;
            int i6 = i5 | i4;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strArr3[i5]);
            sb2.append('|');
            sb2.append(strArr3[i4]);
            strArr3[i6] = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strArr3[i5]);
            sb3.append('|');
            sb3.append(strArr3[i4]);
            sb3.append("|PADDED");
            strArr3[i6 | 8] = StringBuilderCache.release(sb3);
            i3++;
        } while (i3 < 3);
        while (true) {
            String[] strArr4 = FLAGS;
            if (i < strArr4.length) {
                if (strArr4[i] == null) {
                    strArr4[i] = BINARY[i];
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static IllegalArgumentException illegalArgument(String str, Object... objArr) {
        throw new IllegalArgumentException(Util.format(str, objArr));
    }

    public static IOException ioException(String str, Object... objArr) throws IOException {
        throw new IOException(Util.format(str, objArr));
    }

    public static String formatFlags(byte b, byte b2) {
        String str;
        if (b2 == 0) {
            return "";
        }
        if (b != 2 && b != 3) {
            if (b != 4 && b != 6) {
                if (b != 7 && b != 8) {
                    String[] strArr = FLAGS;
                    if (b2 < strArr.length) {
                        str = strArr[b2];
                    } else {
                        str = BINARY[b2];
                    }
                    if (b == 5) {
                        if ((b2 & 4) != 0) {
                            return str.replace("HEADERS", "PUSH_PROMISE");
                        }
                    } else if (b == 0 && (b2 & 32) != 0) {
                        return str.replace("PRIORITY", "COMPRESSED");
                    }
                    return str;
                }
            } else {
                if (b2 == 1) {
                    return "ACK";
                }
                return BINARY[b2];
            }
        }
        return BINARY[b2];
    }

    public static String frameLog(boolean z, int i, int i2, byte b, byte b2) {
        String str;
        String str2;
        String[] strArr = FRAME_NAMES;
        if (b < strArr.length) {
            str = strArr[b];
        } else {
            str = Util.format("0x%02x", Byte.valueOf(b));
        }
        String flags = formatFlags(b, b2);
        Object[] objArr = new Object[5];
        if (z) {
            str2 = "<<";
        } else {
            str2 = ">>";
        }
        objArr[0] = str2;
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = str;
        objArr[4] = flags;
        return Util.format("%s 0x%08x %5d %-13s %s", objArr);
    }
}
