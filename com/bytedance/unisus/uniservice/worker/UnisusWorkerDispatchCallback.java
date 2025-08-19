package com.bytedance.unisus.uniservice.worker;

import com.bytedance.unisus.uniservice.worker.IWorkerInspectorBridge;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes21.dex */
public final class UnisusWorkerDispatchCallback implements IWorkerInspectorBridge.DispatchCallback {
    private final native void dispatchMessageNative(long j, long j2, ByteBuffer byteBuffer);

    @Override // com.bytedance.unisus.uniservice.worker.IWorkerInspectorBridge.DispatchCallback
    public void dispatchMessage(long j, int i, String str) {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bytes.length).order(ByteOrder.nativeOrder());
        byteBufferOrder.put(bytes);
        dispatchMessageNative(j, bytes.length, byteBufferOrder);
    }
}
