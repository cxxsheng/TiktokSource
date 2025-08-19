package com.bytedance.pangle.g;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class h implements k {
    public final ByteBuffer a;

    @Override // com.bytedance.pangle.g.k
    public final long a() {
        return this.a.capacity();
    }

    public h(ByteBuffer byteBuffer) {
        this.a = byteBuffer.slice();
    }

    @Override // com.bytedance.pangle.g.k
    public final void a(j jVar, long j, int i) {
        ByteBuffer byteBufferSlice;
        synchronized (this.a) {
            this.a.position(0);
            int i2 = (int) j;
            this.a.limit(i + i2);
            this.a.position(i2);
            byteBufferSlice = this.a.slice();
        }
        jVar.a(byteBufferSlice);
    }
}
