package com.ss.android.ugc.effectmanager.knadapt;

import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InputStreamByteRead implements ByteReadStream {
    public final InputStream inputStream;

    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public void close() throws IOException {
        this.inputStream.close();
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public int read() {
        return this.inputStream.read();
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public boolean available() {
        if (this.inputStream.available() >= 0) {
            return true;
        }
        return false;
    }

    public InputStreamByteRead(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        this.inputStream = inputStream;
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public int read(byte[] b, int i, int i2) {
        Intrinsics.checkNotNullParameter(b, "b");
        return this.inputStream.read(b, i, i2);
    }
}
