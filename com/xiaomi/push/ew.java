package com.xiaomi.push;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class ew extends eq {
    @Override // com.xiaomi.push.eq
    public int c() {
        if (m1468a().length == 0) {
            return 0;
        }
        return super.c();
    }

    public ew() {
        a("PING", (String) null);
        a("0");
        a(0);
    }

    @Override // com.xiaomi.push.eq
    /* renamed from: a */
    public ByteBuffer mo1465a(ByteBuffer byteBuffer) {
        if (m1468a().length == 0) {
            return byteBuffer;
        }
        return super.mo1465a(byteBuffer);
    }
}
