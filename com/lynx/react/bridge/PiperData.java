package com.lynx.react.bridge;

import com.lynx.tasm.common.LepusBuffer;
import java.nio.ByteBuffer;

/* loaded from: classes26.dex */
public final class PiperData {
    public ByteBuffer LIZ;
    public DataType LIZIZ;
    public final boolean LIZJ;
    public final Object LIZLLL;

    public enum DataType {
        Empty,
        String,
        Map
    }

    public static native long nativeParseStringData(String str);

    public static native void nativeReleaseData(long j);

    public long getNativePtr() {
        return 0L;
    }

    public ByteBuffer getBuffer() {
        return this.LIZ;
    }

    public PiperData() {
        this.LIZIZ = DataType.Empty;
    }

    public final void LIZ() {
        this.LIZIZ = DataType.Empty;
        this.LIZ = null;
    }

    public int getDataType() {
        return this.LIZIZ.ordinal();
    }

    private boolean recycleIfIsDisposable() {
        if (this.LIZJ && this.LIZIZ != DataType.Empty) {
            LIZ();
        }
        return this.LIZJ;
    }

    public final void finalize() throws Throwable {
        super.finalize();
        if (this.LIZIZ != DataType.Empty) {
            LIZ();
        }
    }

    public int getBufferPosition() {
        ByteBuffer byteBuffer = this.LIZ;
        if (byteBuffer == null) {
            return 0;
        }
        return byteBuffer.position();
    }

    public PiperData(Object obj, boolean z) {
        this.LIZIZ = DataType.Empty;
        this.LIZIZ = DataType.Map;
        this.LIZ = LepusBuffer.INSTANCE.encodeMessage(obj);
        this.LIZJ = z;
        this.LIZLLL = obj;
    }
}
