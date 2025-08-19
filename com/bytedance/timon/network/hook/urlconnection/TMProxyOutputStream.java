package com.bytedance.timon.network.hook.urlconnection;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class TMProxyOutputStream extends OutputStream {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(313));
    public final OutputStream b;

    public final ByteArrayOutputStream LIZ() {
        return (ByteArrayOutputStream) this.a.getValue();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        LIZ().close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        LIZ().flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        this.b.write(i);
        LIZ().write(i);
    }

    public TMProxyOutputStream(OutputStream outputStream) {
        this.b = outputStream;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.b.write(bArr);
        LIZ().write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.b.write(bArr, i, i2);
        LIZ().write(bArr, i, i2);
    }
}
