package com.bytedance.unisus.ttpkg;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Format {
    public final Compression compression;
    public final byte[] digest;
    public final DigestMethod digestMethod;
    public final boolean encrypted;
    public final int version;

    public final Format copy(Compression compression, boolean z, int i, DigestMethod digestMethod, byte[] bArr) {
        return new Format(compression, z, i, digestMethod, bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Format)) {
            return false;
        }
        Format format = (Format) obj;
        return Intrinsics.areEqual(this.compression, format.compression) && this.encrypted == format.encrypted && this.version == format.version && Intrinsics.areEqual(this.digestMethod, format.digestMethod) && Intrinsics.areEqual(this.digest, format.digest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Compression compression = this.compression;
        int iHashCode = (compression != null ? compression.hashCode() : 0) * 31;
        boolean z = this.encrypted;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (((iHashCode + i) * 31) + this.version) * 31;
        DigestMethod digestMethod = this.digestMethod;
        int iHashCode2 = (i2 + (digestMethod != null ? digestMethod.hashCode() : 0)) * 31;
        byte[] bArr = this.digest;
        return iHashCode2 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Format(compression=");
        sb.append(this.compression);
        sb.append(", encrypted=");
        sb.append(this.encrypted);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", digestMethod=");
        sb.append(this.digestMethod);
        sb.append(", digest=");
        sb.append(Arrays.toString(this.digest));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final Compression getCompression() {
        return this.compression;
    }

    public final byte[] getDigest() {
        return this.digest;
    }

    public final DigestMethod getDigestMethod() {
        return this.digestMethod;
    }

    public final boolean getEncrypted() {
        return this.encrypted;
    }

    public final int getVersion() {
        return this.version;
    }

    public Format(Compression compression, boolean z, int i, DigestMethod digestMethod, byte[] bArr) {
        this.compression = compression;
        this.encrypted = z;
        this.version = i;
        this.digestMethod = digestMethod;
        this.digest = bArr;
    }
}
