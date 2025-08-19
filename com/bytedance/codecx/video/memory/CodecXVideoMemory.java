package com.bytedance.codecx.video.memory;

/* loaded from: classes48.dex */
public abstract class CodecXVideoMemory implements CodecXVideoMemoryInterface {
    public long nativeHandle;
    public RefObject refCounted = new RefObject(new Runnable() { // from class: X.1HV9
        @Override // java.lang.Runnable
        public final void run() {
            this.a.lambda$new$0();
        }
    });

    public static native void nativeReleaseVideoMemory(long j);

    @Override // com.bytedance.codecx.video.memory.CodecXVideoMemoryInterface
    public long getNativeHandle() {
        return this.nativeHandle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        long j = this.nativeHandle;
        if (j != 0) {
            nativeReleaseVideoMemory(j);
            this.nativeHandle = 0L;
        }
    }

    public boolean isNullPointer() {
        if (this.nativeHandle == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.codecx.video.memory.CodecXVideoMemoryInterface, com.bytedance.codecx.base.RefCounted
    public synchronized void release() {
        this.refCounted.release();
    }

    @Override // com.bytedance.codecx.video.memory.CodecXVideoMemoryInterface, com.bytedance.codecx.base.RefCounted
    public synchronized void retain() {
        this.refCounted.retain();
    }

    public CodecXVideoMemory(long j) {
        this.nativeHandle = j;
    }
}
