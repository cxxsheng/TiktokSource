package javax.jmdns.impl.util;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Map;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes30.dex */
public class ByteWrangler {
    public static final String TAG = "ByteWrangler";
    public static final byte[] NO_VALUE = new byte[0];
    public static final byte[] EMPTY_TXT = {0};
    public static final Charset CHARSET_UTF_8 = Charset.forName("UTF-8");

    public static String readUTF(byte[] bArr) {
        return readUTF(bArr, 0, bArr.length);
    }

    public static byte[] encodeText(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(100);
        writeUTF(byteArrayOutputStream2, str);
        byte[] byteArray = byteArrayOutputStream2.toByteArray();
        if (byteArray.length > 255) {
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot have individual values larger that 255 chars. Offending value: ");
            sb.append(str);
            JmdnsLogger.warn(str2, StringBuilderCache.release(sb));
            return EMPTY_TXT;
        }
        byteArrayOutputStream.write((byte) byteArray.length);
        byteArrayOutputStream.write(byteArray, 0, byteArray.length);
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        if (byteArray2.length <= 0) {
            return EMPTY_TXT;
        }
        return byteArray2;
    }

    public static byte[] textFromProperties(Map<String, ?> map) {
        String strRelease;
        byte[] byteArray = null;
        if (map != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(100);
                    writeUTF(byteArrayOutputStream2, key);
                    if (value != null) {
                        if (value instanceof String) {
                            byteArrayOutputStream2.write(61);
                            writeUTF(byteArrayOutputStream2, (String) value);
                        } else if (value instanceof byte[]) {
                            byte[] bArr = (byte[]) value;
                            if (bArr.length > 0) {
                                byteArrayOutputStream2.write(61);
                                byteArrayOutputStream2.write(bArr, 0, bArr.length);
                            } else {
                                value = null;
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Invalid property value: ");
                            sb.append(value);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                    if (byteArray2.length > 255) {
                        String str = TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Cannot have individual values larger that 255 chars. Offending value: ");
                        sb2.append(key);
                        if (value == null) {
                            strRelease = "";
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("=");
                            sb3.append(value);
                            strRelease = StringBuilderCache.release(sb3);
                        }
                        sb2.append(strRelease);
                        JmdnsLogger.warn(str, StringBuilderCache.release(sb2));
                        return EMPTY_TXT;
                    }
                    byteArrayOutputStream.write((byte) byteArray2.length);
                    byteArrayOutputStream.write(byteArray2, 0, byteArray2.length);
                }
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("unexpected exception: ");
                sb4.append(e);
                throw new RuntimeException(StringBuilderCache.release(sb4));
            }
        }
        if (byteArray != null && byteArray.length > 0) {
            return byteArray;
        }
        return EMPTY_TXT;
    }

    public static void writeUTF(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes(CHARSET_UTF_8));
    }

    public static void readProperties(Map<String, byte[]> map, byte[] bArr) {
        if (bArr != null) {
            int i = 0;
            while (i < bArr.length) {
                int i2 = i + 1;
                int i3 = bArr[i] & 255;
                if (i3 != 0 && (i = i2 + i3) <= bArr.length) {
                    int i4 = 0;
                    while (i4 < i3 && bArr[i2 + i4] != 61) {
                        i4++;
                    }
                    String utf = readUTF(bArr, i2, i4);
                    if (utf == null) {
                        map.clear();
                        return;
                    } else if (i4 == i3) {
                        map.put(utf, NO_VALUE);
                    } else {
                        int i5 = i4 + 1;
                        int i6 = i3 - i5;
                        byte[] bArr2 = new byte[i6];
                        System.arraycopy(bArr, i2 + i5, bArr2, 0, i6);
                        map.put(utf, bArr2);
                    }
                } else {
                    map.clear();
                    return;
                }
            }
        }
    }

    public static String readUTF(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, CHARSET_UTF_8);
    }
}
