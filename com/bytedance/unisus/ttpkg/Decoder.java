package com.bytedance.unisus.ttpkg;

import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public final class Decoder {
    public final long handle;

    public final void destroy() {
        PackageDecoderKt.DestroyHandle(this.handle);
    }

    public final int getFormat(byte[] bArr) {
        return PackageDecoderKt.GetFormat(this.handle, bArr);
    }

    public final int read(ByteBuffer byteBuffer) {
        return PackageDecoderKt.Read(this.handle, byteBuffer);
    }

    public final void write(ByteBuffer byteBuffer) {
        PackageDecoderKt.Write(this.handle, byteBuffer);
    }

    public Decoder(String str) {
        this.handle = PackageDecoderKt.CreateHandle(str);
    }

    public final int read(byte[] bArr, int i, int i2) {
        return PackageDecoderKt.ReadBytes(this.handle, bArr, i, i2);
    }

    public final void write(byte[] bArr, int i, int i2) {
        PackageDecoderKt.WriteBytes(this.handle, bArr, i, i2);
    }

    public final int process(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        return PackageDecoderKt.ProcessBytes(this.handle, bArr, i, i2, bArr2, i3, i4);
    }
}
