package com.bytedance.unisus.unicorn;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.JvmStatic;

/* loaded from: classes4.dex */
public final class BufferPool {
    public static final BufferPool INSTANCE = new BufferPool();
    public static final AtomicReference<ByteBuffer> buf0 = new AtomicReference<>();
    public static final AtomicReference<ByteBuffer> buf1 = new AtomicReference<>();

    @JvmStatic
    public static final native ByteBuffer AllocUninitialized();

    @JvmStatic
    public static final native void ReleaseUnsafe(ByteBuffer byteBuffer);

    @JvmStatic
    public static final ByteBuffer alloc() {
        ByteBuffer andSet = buf0.getAndSet(null);
        if (andSet == null) {
            ByteBuffer andSet2 = buf1.getAndSet(null);
            if (andSet2 == null) {
                return AllocUninitialized();
            }
            return andSet2;
        }
        return andSet;
    }

    @JvmStatic
    public static final void release(ByteBuffer byteBuffer) {
        ByteBuffer andSet;
        ByteBuffer andSet2 = buf0.getAndSet(byteBuffer);
        if (andSet2 != null && (andSet = buf1.getAndSet(andSet2)) != null) {
            ReleaseUnsafe(andSet);
        }
    }
}
