package com.loc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes41.dex */
public abstract class cx {
    public cz a;
    public ByteBuffer b;

    public cx(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        this.b = byteBufferAllocate;
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        this.a = new cz(this.b);
    }

    public final cx a() {
        this.a.a(this.b);
        return this;
    }
}
