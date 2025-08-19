package com.loc;

import java.nio.ByteBuffer;

/* loaded from: classes41.dex */
public final class cz extends gf {
    public cz(ByteBuffer byteBuffer) {
        super(byteBuffer);
    }

    @Override // com.loc.gf
    public final int a(CharSequence charSequence) {
        try {
            return super.a(charSequence);
        } catch (Throwable th) {
            el.a(th);
            return super.a("");
        }
    }
}
