package com.lynx.react.bridge.mapbuffer;

import X.AbstractC2295361EmB;
import X.InterfaceC2292081Egt;
import X.InterfaceC2292161Eh1;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class ReadableCompactArrayBuffer extends AbstractC2295361EmB implements InterfaceC2292161Eh1 {
    @Override // X.AbstractC2295361EmB
    public final int LIZ(int i) {
        return (i * 8) + 8;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC2292081Egt> iterator() {
        return new Iterator<InterfaceC2292081Egt>(this) { // from class: X.1Eh2
            public final C2292191Eh4 a;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.a.hasNext();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.1Egt, java.lang.Object] */
            @Override // java.util.Iterator
            public final InterfaceC2292081Egt next() {
                return this.a.next();
            }

            {
                this.getClass();
                this.a = new C2292191Eh4(this);
            }
        };
    }

    public ReadableCompactArrayBuffer(ByteBuffer byteBuffer, int i) {
        super(byteBuffer, i, 0);
    }

    public static ReadableCompactArrayBuffer fromByteBufferWithCount(byte[] bArr, int i) {
        if (bArr == null) {
            return null;
        }
        return new ReadableCompactArrayBuffer(ByteBuffer.wrap(bArr), i);
    }
}
