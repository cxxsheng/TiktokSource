package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public class ig extends ij {
    public InputStream a;

    /* renamed from: a, reason: collision with other field name */
    public OutputStream f938a;

    public ig() {
    }

    public ig(OutputStream outputStream) {
        this.f938a = outputStream;
    }

    @Override // com.xiaomi.push.ij
    /* renamed from: a, reason: collision with other method in class */
    public void mo1698a(byte[] bArr, int i, int i2) throws ik, IOException {
        OutputStream outputStream = this.f938a;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i, i2);
                return;
            } catch (IOException e) {
                throw new ik(0, e);
            }
        }
        throw new ik(1, "Cannot write to null outputStream");
    }

    @Override // com.xiaomi.push.ij
    public int a(byte[] bArr, int i, int i2) throws ik, IOException {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            try {
                int i3 = inputStream.read(bArr, i, i2);
                if (i3 >= 0) {
                    return i3;
                }
                throw new ik(4);
            } catch (IOException e) {
                throw new ik(0, e);
            }
        }
        throw new ik(1, "Cannot read from null inputStream");
    }
}
