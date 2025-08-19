package com.ss.ugc.effectplatform.bridge.network;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class EmptyByteReadStream implements ByteReadStream {
    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public final boolean available() {
        return false;
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public final void close() {
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public final int read() {
        return 0;
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public final int read(byte[] b, int i, int i2) {
        Intrinsics.checkNotNullParameter(b, "b");
        return 0;
    }
}
