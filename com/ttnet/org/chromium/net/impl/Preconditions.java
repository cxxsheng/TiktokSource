package com.ttnet.org.chromium.net.impl;

import java.nio.ByteBuffer;

/* loaded from: classes49.dex */
public final class Preconditions {
    public static void checkDirect(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
        } else {
            throw new IllegalArgumentException("byteBuffer must be a direct ByteBuffer.");
        }
    }

    public static void checkHasRemaining(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
        } else {
            throw new IllegalArgumentException("ByteBuffer is already full.");
        }
    }
}
