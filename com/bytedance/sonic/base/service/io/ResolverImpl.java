package com.bytedance.sonic.base.service.io;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ResolverImpl implements ISonicResolver {
    public boolean LIZ;
    public final long LIZIZ;

    private final native void nativeReject(long j, String str);

    private final native void nativeResolve(long j, ByteBuffer byteBuffer);

    private final native void nativeResolveBytes(long j, byte[] bArr, int i, int i2);

    private final native void nativeResolveFile(long j, String str);

    public ResolverImpl(long j) {
        this.LIZIZ = j;
    }

    @Override // com.bytedance.sonic.base.service.io.ISonicResolver
    public final void reject(IOException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.LIZ) {
            this.LIZ = true;
            long j = this.LIZIZ;
            String message = e.getMessage();
            if (message == null) {
                message = "UnknownError";
            }
            nativeReject(j, message);
            return;
        }
        throw new RuntimeException("request has been resolved");
    }

    @Override // com.bytedance.sonic.base.service.io.ISonicResolver
    public final void resolve(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!this.LIZ) {
            this.LIZ = true;
            long j = this.LIZIZ;
            String path = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "file.path");
            nativeResolveFile(j, path);
            return;
        }
        throw new RuntimeException("request has been resolved");
    }

    @Override // com.bytedance.sonic.base.service.io.ISonicResolver
    public final void resolve(byte[] bytes, int i, int i2) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (!this.LIZ) {
            this.LIZ = true;
            nativeResolveBytes(this.LIZIZ, bytes, i, i2);
            return;
        }
        throw new RuntimeException("request has been resolved");
    }
}
