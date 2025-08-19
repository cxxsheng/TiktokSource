package com.bytedance.unisus.unicorn;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;

/* loaded from: classes4.dex */
public final class BufferPoolKt {
    public static final void BufferPool(Function1<? super ByteBuffer, Unit> function1) {
        ByteBuffer byteBufferAlloc = BufferPool.alloc();
        try {
            function1.invoke(byteBufferAlloc);
        } finally {
            InlineMarker.finallyStart(1);
            BufferPool.release(byteBufferAlloc);
            InlineMarker.finallyEnd(1);
        }
    }
}
