package com.ss.avframework.livestreamv2.utils;

import android.util.AndroidRuntimeException;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class TinyGLTextureFrameBufferPool {
    public boolean mReleased;
    public final ThreadUtils.ThreadChecker mThreadChecker;
    public final List<TinyGLTextureFrameBuffer> mTinyTextureBufferList;

    public TinyGLTextureFrameBufferPool() {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.mThreadChecker = threadChecker;
        threadChecker.checkIsOnValidThread();
        this.mTinyTextureBufferList = new ArrayList();
        if (GlUtil.nativeIsOpenGlThread()) {
        } else {
            throw new AndroidRuntimeException("BUG, current thread is not gl thread.");
        }
    }

    public void release() {
        if (this.mReleased) {
            return;
        }
        this.mThreadChecker.checkIsOnValidThread();
        this.mReleased = true;
        for (TinyGLTextureFrameBuffer tinyGLTextureFrameBuffer : this.mTinyTextureBufferList) {
            if (tinyGLTextureFrameBuffer != null) {
                tinyGLTextureFrameBuffer.locked = true;
                tinyGLTextureFrameBuffer.glTextureFrameBuffer.release();
            }
        }
    }

    public void removeUnLockedFrameBuffers() {
        this.mThreadChecker.checkIsOnValidThread();
        Iterator<TinyGLTextureFrameBuffer> it = this.mTinyTextureBufferList.iterator();
        while (it.hasNext()) {
            TinyGLTextureFrameBuffer next = it.next();
            if (!next.locked) {
                next.glTextureFrameBuffer.release();
                it.remove();
            }
        }
    }

    public void unlockTextureFrameBuffer(TinyGLTextureFrameBuffer tinyGLTextureFrameBuffer) {
        if (tinyGLTextureFrameBuffer != null) {
            this.mThreadChecker.checkIsOnValidThread();
            tinyGLTextureFrameBuffer.locked = false;
        }
    }

    private TinyGLTextureFrameBuffer genTextureFrameBufferWithSize(int i, int i2) {
        GlTextureFrameBuffer glTextureFrameBuffer = new GlTextureFrameBuffer(6408);
        glTextureFrameBuffer.setSize(i, i2);
        TinyGLTextureFrameBuffer tinyGLTextureFrameBuffer = new TinyGLTextureFrameBuffer(glTextureFrameBuffer, i, i2, true);
        this.mTinyTextureBufferList.add(tinyGLTextureFrameBuffer);
        return tinyGLTextureFrameBuffer;
    }

    public TinyGLTextureFrameBuffer lockTextureFrameBuffer(int i, int i2) {
        this.mThreadChecker.checkIsOnValidThread();
        if (this.mReleased) {
            return null;
        }
        for (TinyGLTextureFrameBuffer tinyGLTextureFrameBuffer : this.mTinyTextureBufferList) {
            if (tinyGLTextureFrameBuffer.width == i && tinyGLTextureFrameBuffer.height == i2 && !tinyGLTextureFrameBuffer.locked) {
                tinyGLTextureFrameBuffer.locked = true;
                return tinyGLTextureFrameBuffer;
            }
        }
        return genTextureFrameBufferWithSize(i, i2);
    }

    public static class TinyGLTextureFrameBuffer {
        public GlTextureFrameBuffer glTextureFrameBuffer;
        public int height;
        public boolean locked;
        public int width;

        public TinyGLTextureFrameBuffer(GlTextureFrameBuffer glTextureFrameBuffer, int i, int i2, boolean z) {
            this.glTextureFrameBuffer = glTextureFrameBuffer;
            this.width = i;
            this.height = i2;
            this.locked = z;
        }
    }
}
