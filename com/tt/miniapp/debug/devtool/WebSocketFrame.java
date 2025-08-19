package com.tt.miniapp.debug.devtool;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes40.dex */
public class WebSocketFrame {
    public boolean fin;
    public boolean hasMask;
    public byte[] maskingKey;
    public byte opcode;
    public byte[] payloadData;
    public long payloadLen;
    public boolean rsv1;
    public boolean rsv2;
    public boolean rsv3;

    public static byte[] encodeLength(long j) {
        return j <= 125 ? new byte[]{(byte) j} : j <= EnvExperiment.INTERVAL_MASK ? new byte[]{126, (byte) ((j >> 8) & 255), (byte) (j & 255)} : new byte[]{Byte.MAX_VALUE, (byte) ((j >> 56) & 255), (byte) ((j >> 48) & 255), (byte) ((j >> 40) & 255), (byte) ((j >> 32) & 255), (byte) ((j >> 24) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 8) & 255), (byte) (j & 255)};
    }

    private byte encodeFirstByte() {
        byte b;
        if (this.fin) {
            b = (byte) 128;
        } else {
            b = 0;
        }
        if (this.rsv1) {
            b = (byte) (b | 64);
        }
        if (this.rsv2) {
            b = (byte) (b | 32);
        }
        if (this.rsv3) {
            b = (byte) (b | 16);
        }
        return (byte) (b | (this.opcode & 15));
    }

    public static byte[] decodeMaskingKey(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4];
        readBytesOrThrow(inputStream, bArr, 0, 4);
        return bArr;
    }

    public static byte readByteOrThrow(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return (byte) i;
        }
        throw new EOFException();
    }

    private void decodeFirstByte(byte b) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if ((b & 128) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.fin = z;
        if ((b & 64) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.rsv1 = z2;
        if ((b & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.rsv2 = z3;
        if ((b & 16) == 0) {
            z4 = false;
        }
        this.rsv3 = z4;
        this.opcode = (byte) (b & 15);
    }

    public void writeTo(BufferedOutputStream bufferedOutputStream) throws IOException {
        bufferedOutputStream.write(encodeFirstByte());
        byte[] bArrEncodeLength = encodeLength(this.payloadLen);
        if (this.hasMask) {
            bArrEncodeLength[0] = (byte) (bArrEncodeLength[0] | 128);
        }
        bufferedOutputStream.write(bArrEncodeLength, 0, bArrEncodeLength.length);
        if (!this.hasMask) {
            bufferedOutputStream.write(this.payloadData, 0, (int) this.payloadLen);
            return;
        }
        throw new UnsupportedOperationException("Writing masked data not implemented");
    }

    public void readFrom(BufferedInputStream bufferedInputStream) throws IOException {
        boolean z;
        byte[] bArrDecodeMaskingKey;
        decodeFirstByte(readByteOrThrow(bufferedInputStream));
        byte byteOrThrow = readByteOrThrow(bufferedInputStream);
        if ((byteOrThrow & 128) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasMask = z;
        this.payloadLen = decodeLength((byte) (byteOrThrow & (-129)), bufferedInputStream);
        if (this.hasMask) {
            bArrDecodeMaskingKey = decodeMaskingKey(bufferedInputStream);
        } else {
            bArrDecodeMaskingKey = null;
        }
        this.maskingKey = bArrDecodeMaskingKey;
        long j = this.payloadLen;
        byte[] bArr = new byte[(int) j];
        this.payloadData = bArr;
        readBytesOrThrow(bufferedInputStream, bArr, 0, (int) j);
        byte[] bArr2 = this.maskingKey;
        if (bArr2 != null) {
            unmask(bArr2, this.payloadData, 0, (int) this.payloadLen);
        }
    }

    private long decodeLength(byte b, InputStream inputStream) throws IOException {
        if (b <= 125) {
            return b;
        }
        if (b == 126) {
            return ((readByteOrThrow(inputStream) & 255) << 8) | (readByteOrThrow(inputStream) & 255);
        }
        if (b == Byte.MAX_VALUE) {
            long byteOrThrow = 0;
            int i = 0;
            do {
                byteOrThrow = (byteOrThrow | (readByteOrThrow(inputStream) & 255)) << 8;
                i++;
            } while (i < 8);
            return byteOrThrow;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected length byte: ");
        sb.append((int) b);
        throw new IOException(StringBuilderCache.release(sb));
    }

    public static void readBytesOrThrow(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        while (i2 > 0) {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 != -1) {
                i2 -= i3;
                i += i3;
            } else {
                throw new EOFException();
            }
        }
    }

    public static void unmask(byte[] bArr, byte[] bArr2, int i, int i2) {
        int i3 = 0;
        while (true) {
            int i4 = i2 - 1;
            if (i2 > 0) {
                bArr2[i] = (byte) (bArr[i3 % bArr.length] ^ bArr2[i]);
                i++;
                i2 = i4;
                i3++;
            } else {
                return;
            }
        }
    }
}
