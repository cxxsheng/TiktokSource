package com.taobao.accs.utl;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public class h extends ByteArrayInputStream {
    public int a() {
        return read() & 255;
    }

    public int b() {
        return (a() << 8) | a();
    }

    public byte[] c() throws IOException {
        byte[] bArr = new byte[available()];
        read(bArr);
        return bArr;
    }

    public h(byte[] bArr) {
        super(bArr);
    }

    public String a(int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = read(bArr);
        if (i2 == i) {
            return new String(bArr, "utf-8");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read len not match. ask for ");
        sb.append(i);
        sb.append(" but read for ");
        sb.append(i2);
        throw new IOException(StringBuilderCache.release(sb));
    }
}
