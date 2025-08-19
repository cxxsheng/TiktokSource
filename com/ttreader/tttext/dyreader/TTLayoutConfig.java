package com.ttreader.tttext.dyreader;

/* loaded from: classes49.dex */
public class TTLayoutConfig {
    public final long LIZ = nativeCreateConfig();

    private native long nativeCreateConfig();

    private native void nativeDestroyConfig(long j);

    private native void nativeUpdateConfig(long j, byte[] bArr);

    public final void finalize() throws Throwable {
        super.finalize();
        nativeDestroyConfig(this.LIZ);
    }
}
