package com.bytedance.codecx.video;

import android.opengl.EGLContext;
import com.bytedance.codecx.video.memory.RefObject;

/* loaded from: classes48.dex */
public class CodecXVideoFrameHelper implements CodecXVideoFrameHelperInterface {
    public long nativeHandle;
    public RefObject refCounted = new RefObject(new Runnable() { // from class: X.1HV8
        @Override // java.lang.Runnable
        public final void run() {
            this.a.lambda$new$0();
        }
    });

    public static native long nativeCreateCodecXVideoFrameHelperOpenGL(long j);

    public static native void nativeReleaseVideoFrameHelper(long j);

    @Override // com.bytedance.codecx.video.CodecXVideoFrameHelperInterface
    public long getNativeHandle() {
        return this.nativeHandle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        long j = this.nativeHandle;
        if (j != 0) {
            nativeReleaseVideoFrameHelper(j);
            this.nativeHandle = 0L;
        }
    }

    @Override // com.bytedance.codecx.video.CodecXVideoFrameHelperInterface, com.bytedance.codecx.base.RefCounted
    public synchronized void release() {
        this.refCounted.release();
    }

    @Override // com.bytedance.codecx.video.CodecXVideoFrameHelperInterface, com.bytedance.codecx.base.RefCounted
    public synchronized void retain() {
        this.refCounted.retain();
    }

    public static CodecXVideoFrameHelperInterface createCodecXVideoFrameHelperOpenGL(EGLContext eGLContext) {
        return new CodecXVideoFrameHelper(nativeCreateCodecXVideoFrameHelperOpenGL(CodecXEglBaseUtils.getNativeEGLContext(eGLContext)));
    }

    public CodecXVideoFrameHelper(long j) {
        this.nativeHandle = j;
    }
}
