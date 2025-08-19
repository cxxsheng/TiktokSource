package com.bytedance.pangle.f.a;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class b {
    public InputStream a;
    public int b;

    public final void b() throws IOException {
        long jSkip = this.a.skip(4L);
        this.b = (int) (this.b + jSkip);
        if (jSkip == 4) {
        } else {
            throw new EOFException();
        }
    }

    public final int a() throws IOException {
        int i = 0;
        int i2 = 0;
        do {
            int i3 = this.a.read();
            if (i3 != -1) {
                this.b++;
                i2 |= i3 << i;
                i += 8;
            } else {
                throw new EOFException();
            }
        } while (i != 32);
        return i2;
    }

    public b(InputStream inputStream) {
        a(inputStream);
    }

    public final void a(InputStream inputStream) {
        this.a = inputStream;
        this.b = 0;
    }

    public final int[] a(int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        while (i > 0) {
            iArr[i2] = a();
            i--;
            i2++;
        }
        return iArr;
    }

    public final void b(int i) throws IOException {
        int iA = a();
        if (iA == i) {
        } else {
            throw new IOException(String.format("Expected: 0x%08x got: 0x%08x", Integer.valueOf(i), Integer.valueOf(iA)));
        }
    }
}
