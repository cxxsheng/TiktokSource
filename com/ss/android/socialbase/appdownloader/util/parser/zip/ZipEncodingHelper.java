package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes30.dex */
public abstract class ZipEncodingHelper {
    public static final byte[] HEX_DIGITS;
    public static final ZipEncoding UTF8_ZIP_ENCODING;
    public static final Map<String, SimpleEncodingHolder> simpleEncodings;

    public static class SimpleEncodingHolder {
        public Simple8BitZipEncoding encoding;
        public final char[] highChars;

        public synchronized Simple8BitZipEncoding getEncoding() {
            if (this.encoding == null) {
                this.encoding = new Simple8BitZipEncoding(this.highChars);
            }
            return this.encoding;
        }

        public SimpleEncodingHolder(char[] cArr) {
            this.highChars = cArr;
        }
    }

    static {
        HashMap map = new HashMap();
        SimpleEncodingHolder simpleEncodingHolder = new SimpleEncodingHolder(new char[]{199, 252, 233, 226, 228, 224, 229, 231, 234, 235, 232, 239, 238, 236, 196, 197, 201, 230, 198, 244, 246, 242, 251, 249, 255, 214, 220, 162, 163, 165, 8359, 402, 225, 237, 243, 250, 241, 209, 170, 186, 191, 8976, 172, 189, 188, 161, 171, 187, 9617, 9618, 9619, 9474, 9508, 9569, 9570, 9558, 9557, 9571, 9553, 9559, 9565, 9564, 9563, 9488, 9492, 9524, 9516, 9500, 9472, 9532, 9566, 9567, 9562, 9556, 9577, 9574, 9568, 9552, 9580, 9575, 9576, 9572, 9573, 9561, 9560, 9554, 9555, 9579, 9578, 9496, 9484, 9608, 9604, 9612, 9616, 9600, 945, 223, 915, 960, 931, 963, 181, 964, 934, 920, 937, 948, 8734, 966, 949, 8745, 8801, 177, 8805, 8804, 8992, 8993, 247, 8776, 176, 8729, 183, 8730, 8319, 178, 9632, 160});
        map.put("CP437", simpleEncodingHolder);
        map.put("Cp437", simpleEncodingHolder);
        map.put("cp437", simpleEncodingHolder);
        map.put("IBM437", simpleEncodingHolder);
        map.put("ibm437", simpleEncodingHolder);
        SimpleEncodingHolder simpleEncodingHolder2 = new SimpleEncodingHolder(new char[]{199, 252, 233, 226, 228, 224, 229, 231, 234, 235, 232, 239, 238, 236, 196, 197, 201, 230, 198, 244, 246, 242, 251, 249, 255, 214, 220, 248, 163, 216, 215, 402, 225, 237, 243, 250, 241, 209, 170, 186, 191, 174, 172, 189, 188, 161, 171, 187, 9617, 9618, 9619, 9474, 9508, 193, 194, 192, 169, 9571, 9553, 9559, 9565, 162, 165, 9488, 9492, 9524, 9516, 9500, 9472, 9532, 227, 195, 9562, 9556, 9577, 9574, 9568, 9552, 9580, 164, 240, 208, 202, 203, 200, 305, 205, 206, 207, 9496, 9484, 9608, 9604, 166, 204, 9600, 211, 223, 212, 210, 245, 213, 181, 254, 222, 218, 219, 217, 253, 221, 175, 180, 173, 177, 8215, 190, 182, 167, 247, 184, 176, 168, 183, 185, 179, 178, 9632, 160});
        map.put("CP850", simpleEncodingHolder2);
        map.put("Cp850", simpleEncodingHolder2);
        map.put("cp850", simpleEncodingHolder2);
        map.put("IBM850", simpleEncodingHolder2);
        map.put("ibm850", simpleEncodingHolder2);
        simpleEncodings = Collections.unmodifiableMap(map);
        HEX_DIGITS = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
        UTF8_ZIP_ENCODING = new FallbackZipEncoding("UTF8");
    }

    public static void prepareBufferForRead(Buffer buffer) {
        buffer.limit(buffer.position());
        buffer.rewind();
    }

    public static boolean isUTF8(String str) {
        if (str == null) {
            str = System.getProperty("file.encoding");
        }
        if (!"UTF8".equalsIgnoreCase(str) && !"utf-8".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static ZipEncoding getZipEncoding(String str) {
        if (isUTF8(str)) {
            return UTF8_ZIP_ENCODING;
        }
        if (str == null) {
            return new FallbackZipEncoding();
        }
        SimpleEncodingHolder simpleEncodingHolder = simpleEncodings.get(str);
        if (simpleEncodingHolder != null) {
            return simpleEncodingHolder.getEncoding();
        }
        try {
            return new NioZipEncoding(Charset.forName(str));
        } catch (UnsupportedCharsetException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.zip4", "gzenc5", "java/nio/charset/UnsupportedCharsetException", ProfileManager.VERSION);
            return new FallbackZipEncoding(str);
        }
    }

    public static ByteBuffer growBuffer(ByteBuffer byteBuffer, int i) {
        prepareBufferForRead(byteBuffer);
        int iCapacity = byteBuffer.capacity() * 2;
        if (iCapacity >= i) {
            i = iCapacity;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.put(byteBuffer);
        return byteBufferAllocate;
    }

    public static void appendSurrogate(ByteBuffer byteBuffer, char c) {
        byteBuffer.put((byte) 37);
        byteBuffer.put((byte) 85);
        byte[] bArr = HEX_DIGITS;
        byteBuffer.put(bArr[(c >> '\f') & 15]);
        byteBuffer.put(bArr[(c >> '\b') & 15]);
        byteBuffer.put(bArr[(c >> 4) & 15]);
        byteBuffer.put(bArr[c & 15]);
    }
}
