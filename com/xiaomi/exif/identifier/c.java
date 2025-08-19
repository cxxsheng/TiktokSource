package com.xiaomi.exif.identifier;

import com.xiaomi.exif.i;

/* loaded from: classes41.dex */
public final class c extends b {
    public static final byte[] b = "ICC_PROFILE\u0000\u0001\u0001".getBytes(i.a0);
    public byte[] a = null;

    @Override // com.xiaomi.exif.identifier.b
    public final byte[] b() {
        return b;
    }

    @Override // com.xiaomi.exif.identifier.b
    public final byte c() {
        return (byte) -30;
    }

    @Override // com.xiaomi.exif.identifier.b
    public final String d() {
        return "IccProfileIdentifier";
    }

    @Override // com.xiaomi.exif.identifier.b
    public final byte[] a() {
        return this.a;
    }

    @Override // com.xiaomi.exif.identifier.b
    public final void a(byte[] bArr) {
        this.a = bArr;
    }
}
