package com.bytedance.unisus.ttpkg;

import java.io.IOException;
import java.io.InputStream;
import kotlin.collections.ArraysKt;

/* loaded from: classes4.dex */
public final class Transformer extends InputStream {
    public final Decoder decoder;
    public final InputStream input;
    public final byte[] inputBuf;

    public final InputStream getInput() {
        return this.input;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.input.close();
        this.decoder.destroy();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        throw new IOException("use read(bytes: ByteArray)");
    }

    public final Format getFormat() throws IOException {
        byte[] bArr;
        boolean z;
        int format = this.decoder.getFormat(this.inputBuf);
        int i = format >> 16;
        if (i != -1) {
            if (i == 0) {
                int i2 = this.input.read(this.inputBuf, 0, 4096);
                if (i2 != -1) {
                    this.decoder.write(this.inputBuf, 0, i2);
                    return getFormat();
                }
                throw new IOException("unexpected end of stream");
            }
            int i3 = (format >> 8) & 255;
            if (i3 == 0) {
                bArr = null;
            } else {
                bArr = new byte[i3];
                ArraysKt.copyInto(this.inputBuf, bArr, 0, 0, i3);
            }
            Compression compression = Compression.values()[format & 7];
            if ((format & 8) != 0) {
                z = true;
            } else {
                z = false;
            }
            return new Format(compression, z, i, DigestMethod.values()[(format >> 4) & 15], bArr);
        }
        throw new IOException("bad file format");
    }

    public Transformer(String str, InputStream inputStream) {
        int i;
        this.input = inputStream;
        Decoder decoder = new Decoder(str);
        this.decoder = decoder;
        byte[] bArr = new byte[4096];
        this.inputBuf = bArr;
        if (inputStream.available() > 0 && (i = inputStream.read(bArr, 0, 4096)) > 0) {
            decoder.write(bArr, 0, i);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int iProcess;
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.decoder.read(bArr, i, i2);
        if (i3 > 0) {
            return i3;
        }
        if (i3 == -1) {
            throw new IOException("decode failed");
        }
        do {
            int i4 = this.input.read(this.inputBuf, 0, 4096);
            if (i4 == -1) {
                return -1;
            }
            iProcess = this.decoder.process(this.inputBuf, 0, i4, bArr, i, i2);
            if (iProcess > 0) {
                return iProcess;
            }
        } while (iProcess != -1);
        throw new IOException("decode failed");
    }
}
