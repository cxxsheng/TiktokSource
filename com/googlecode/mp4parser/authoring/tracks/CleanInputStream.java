package com.googlecode.mp4parser.authoring.tracks;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes41.dex */
public class CleanInputStream extends FilterInputStream {
    public int prev;
    public int prevprev;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i = super.read();
        if (i == 3 && this.prevprev == 0 && this.prev == 0) {
            this.prevprev = -1;
            this.prev = -1;
            i = super.read();
        }
        this.prevprev = this.prev;
        this.prev = i;
        return i;
    }

    public CleanInputStream(InputStream inputStream) {
        super(inputStream);
        this.prevprev = -1;
        this.prev = -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr != null) {
            if (i >= 0 && i2 >= 0 && i2 <= bArr.length - i) {
                if (i2 == 0) {
                    return 0;
                }
                int i3 = read();
                if (i3 == -1) {
                    return -1;
                }
                bArr[i] = (byte) i3;
                int i4 = 1;
                while (i4 < i2) {
                    try {
                        int i5 = read();
                        if (i5 == -1) {
                            break;
                        }
                        bArr[i + i4] = (byte) i5;
                        i4++;
                    } catch (IOException unused) {
                    }
                }
                return i4;
            }
            throw new IndexOutOfBoundsException();
        }
        throw null;
    }
}
