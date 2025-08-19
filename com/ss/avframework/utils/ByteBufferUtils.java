package com.ss.avframework.utils;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class ByteBufferUtils {
    public static ByteBuffer clone(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity());
        byteBuffer.rewind();
        byteBufferAllocate.put(byteBuffer);
        byteBuffer.rewind();
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }
}
