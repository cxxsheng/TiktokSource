package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public abstract class ij {
    public abstract int a(byte[] bArr, int i, int i2);

    public void a(int i) {
    }

    /* renamed from: a */
    public abstract void mo1698a(byte[] bArr, int i, int i2);

    public byte[] a() {
        return null;
    }

    public int a_() {
        return 0;
    }

    public int b() {
        return -1;
    }

    public int b(byte[] bArr, int i, int i2) throws ik {
        int i3 = 0;
        while (i3 < i2) {
            int iA = a(bArr, i + i3, i2 - i3);
            if (iA > 0) {
                i3 += iA;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cannot read. Remote side has closed. Tried to read ");
                sb.append(i2);
                sb.append(" bytes, but only got ");
                sb.append(i3);
                sb.append(" bytes.");
                throw new ik(StringBuilderCache.release(sb));
            }
        }
        return i3;
    }
}
