package com.squareup.wire;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import okio.BufferedSink;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class ProtoWriter {
    public final BufferedSink sink;

    public static int decodeZigZag32(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long decodeZigZag64(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int encodeZigZag32(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static long encodeZigZag64(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int varint32Size(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int varint64Size(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public ProtoWriter(BufferedSink bufferedSink) {
        this.sink = bufferedSink;
    }

    public void writeBytes(ByteString byteString) {
        this.sink.write(byteString);
    }

    public void writeFixed32(int i) {
        this.sink.writeIntLe(i);
    }

    public void writeFixed64(long j) {
        this.sink.writeLongLe(j);
    }

    public void writeString(String str) {
        this.sink.writeUtf8(str);
    }

    public static int int32Size(int i) {
        if (i >= 0) {
            return varint32Size(i);
        }
        return 10;
    }

    public static int tagSize(int i) {
        return varint32Size(makeTag(i, FieldEncoding.VARINT));
    }

    public void writeSignedVarint32(int i) {
        if (i >= 0) {
            writeVarint32(i);
        } else {
            writeVarint64(i);
        }
    }

    public void writeVarint32(int i) {
        while ((i & (-128)) != 0) {
            this.sink.writeByte((i & NitaOptAB.OPEN_ALL) | 128);
            i >>>= 7;
        }
        this.sink.writeByte(i);
    }

    public void writeVarint64(long j) {
        while (((-128) & j) != 0) {
            this.sink.writeByte((((int) j) & NitaOptAB.OPEN_ALL) | 128);
            j >>>= 7;
        }
        this.sink.writeByte((int) j);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int utf8Length(java.lang.String r7) {
        /*
            int r6 = r7.length()
            r5 = 0
            r4 = 0
        L6:
            if (r5 >= r6) goto L45
            char r1 = r7.charAt(r5)
            r0 = 128(0x80, float:1.794E-43)
            if (r1 < r0) goto L42
            r0 = 2048(0x800, float:2.87E-42)
            if (r1 >= r0) goto L19
            int r4 = r4 + 2
        L16:
            int r5 = r5 + 1
            goto L6
        L19:
            r0 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r0) goto L3f
            r3 = 57343(0xdfff, float:8.0355E-41)
            if (r1 > r3) goto L3f
            r0 = 56319(0xdbff, float:7.892E-41)
            if (r1 > r0) goto L42
            int r2 = r5 + 1
            if (r2 >= r6) goto L42
            char r1 = r7.charAt(r2)
            r0 = 56320(0xdc00, float:7.8921E-41)
            if (r1 < r0) goto L42
            char r0 = r7.charAt(r2)
            if (r0 > r3) goto L42
            int r4 = r4 + 4
            r5 = r2
            goto L16
        L3f:
            int r4 = r4 + 3
            goto L16
        L42:
            int r4 = r4 + 1
            goto L16
        L45:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.wire.ProtoWriter.utf8Length(java.lang.String):int");
    }

    public static int makeTag(int i, FieldEncoding fieldEncoding) {
        return (i << 3) | fieldEncoding.value;
    }

    public void writeTag(int i, FieldEncoding fieldEncoding) {
        writeVarint32(makeTag(i, fieldEncoding));
    }
}
