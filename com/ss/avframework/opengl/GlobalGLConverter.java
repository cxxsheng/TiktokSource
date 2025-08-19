package com.ss.avframework.opengl;

import com.ss.avframework.livestreamv2.utils.GLConverter;
import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import com.ss.avframework.opengl.GlobalGLConverter;
import com.ss.avframework.utils.ThreadUtils;

/* loaded from: classes8.dex */
public class GlobalGLConverter {
    public static GlobalGLConverter glConverter;
    public final GLConverter mGLConverter;
    public final TinyGLTextureFrameBufferPool mTinyGLTextureFrameBufferPool;
    public final TinyTextureBufferPool mTinyTextureBufferPool;

    private GLConverter getConverter() {
        return this.mGLConverter;
    }

    public static GLConverter converter() {
        return getInstance().getConverter();
    }

    public static GlobalGLConverter getInstance() {
        if (glConverter == null) {
            glConverter = new GlobalGLConverter();
        }
        return glConverter;
    }

    public GlobalGLConverter() {
        final TinyTextureBufferPool[] tinyTextureBufferPoolArr = new TinyTextureBufferPool[1];
        final TinyGLTextureFrameBufferPool[] tinyGLTextureFrameBufferPoolArr = new TinyGLTextureFrameBufferPool[1];
        ThreadUtils.invokeAtFrontUninterruptibly(GLThreadManager.getMainGlHandle(), new Runnable() { // from class: X.0OsO
            @Override // java.lang.Runnable
            public final void run() {
                GlobalGLConverter.lambda$new$0(tinyTextureBufferPoolArr, tinyGLTextureFrameBufferPoolArr);
            }
        });
        TinyTextureBufferPool tinyTextureBufferPool = tinyTextureBufferPoolArr[0];
        this.mTinyTextureBufferPool = tinyTextureBufferPool;
        TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool = tinyGLTextureFrameBufferPoolArr[0];
        this.mTinyGLTextureFrameBufferPool = tinyGLTextureFrameBufferPool;
        this.mGLConverter = new GLConverter(tinyTextureBufferPool, tinyGLTextureFrameBufferPool, GLThreadManager.getMainGlHandle(), true);
    }

    public static /* synthetic */ void lambda$new$0(TinyTextureBufferPool[] tinyTextureBufferPoolArr, TinyGLTextureFrameBufferPool[] tinyGLTextureFrameBufferPoolArr) {
        tinyTextureBufferPoolArr[0] = new TinyTextureBufferPool();
        tinyGLTextureFrameBufferPoolArr[0] = new TinyGLTextureFrameBufferPool();
    }
}
