package com.bytedance.realx.video;

import android.opengl.EGLContext;
import com.bytedance.realx.video.memory.RefObject;

/* loaded from: classes48.dex */
public class RXVideoFrameHelper implements RXVideoFrameHelperInterface {
    public long nativeHandle;
    public RefObject refCounted = new RefObject(new Runnable() { // from class: X.1HVH
        @Override // java.lang.Runnable
        public final void run() {
            this.a.lambda$new$0();
        }
    });

    public static native long nativeCreateRXVideoFrameHelperOpenGL(long j);

    public static native void nativeReleaseVideoFrameHelper(long j);

    @Override // com.bytedance.realx.video.RXVideoFrameHelperInterface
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

    @Override // com.bytedance.realx.video.RXVideoFrameHelperInterface, com.bytedance.realx.base.RefCounted
    public synchronized void release() {
        this.refCounted.release();
    }

    @Override // com.bytedance.realx.video.RXVideoFrameHelperInterface, com.bytedance.realx.base.RefCounted
    public synchronized void retain() {
        this.refCounted.retain();
    }

    public static RXVideoFrameHelperInterface createRXVideoFrameHelperOpenGL(EGLContext eGLContext) {
        return new RXVideoFrameHelper(nativeCreateRXVideoFrameHelperOpenGL(EglBaseUtils.getNativeEGLContext(eGLContext)));
    }

    public RXVideoFrameHelper(long j) {
        this.nativeHandle = j;
    }
}
