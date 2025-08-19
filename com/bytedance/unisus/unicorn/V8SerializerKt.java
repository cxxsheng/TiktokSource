package com.bytedance.unisus.unicorn;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;

/* loaded from: classes4.dex */
public final class V8SerializerKt {
    public static final void V8Serializer(int i, Function1<? super V8Serializer, Unit> function1) {
        ByteBuffer byteBufferAlloc = BufferPool.alloc();
        try {
            function1.invoke(new V8Serializer(byteBufferAlloc, i));
        } finally {
            InlineMarker.finallyStart(1);
            BufferPool.release(byteBufferAlloc);
            InlineMarker.finallyEnd(1);
        }
    }
}
