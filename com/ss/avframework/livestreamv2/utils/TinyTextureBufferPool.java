package com.ss.avframework.livestreamv2.utils;

import android.opengl.GLES20;
import android.util.AndroidRuntimeException;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class TinyTextureBufferPool {
    public boolean mReleased;
    public final ThreadUtils.ThreadChecker mThreadChecker;
    public final List<TinyTextureBuffer> mTinyTextureList;

    public TinyTextureBufferPool() {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.mThreadChecker = threadChecker;
        threadChecker.checkIsOnValidThread();
        this.mTinyTextureList = new ArrayList();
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
        for (TinyTextureBuffer tinyTextureBuffer : this.mTinyTextureList) {
            if (tinyTextureBuffer != null) {
                tinyTextureBuffer.locked = true;
                GLES20.glDeleteTextures(3, tinyTextureBuffer.textures, 0);
            }
        }
    }

    public void removeUnLockedTextures() {
        this.mThreadChecker.checkIsOnValidThread();
        Iterator<TinyTextureBuffer> it = this.mTinyTextureList.iterator();
        while (it.hasNext()) {
            TinyTextureBuffer next = it.next();
            if (!next.locked) {
                GLES20.glDeleteTextures(3, next.textures, 0);
                it.remove();
            }
        }
    }

    public void unlockTexture(TinyTextureBuffer tinyTextureBuffer) {
        if (tinyTextureBuffer != null) {
            this.mThreadChecker.checkIsOnValidThread();
            tinyTextureBuffer.locked = false;
        }
    }

    private int align(int i, int i2) {
        return (((i + i2) - 1) / i2) * i2;
    }

    private TinyTextureBuffer createTextureWithSize(int i, int i2) {
        int i3 = (i + 1) >> 1;
        int i4 = (i2 + 1) >> 1;
        TinyTextureBuffer tinyTextureBuffer = new TinyTextureBuffer(genTextureWithInit(33984, i, i2), genTextureWithInit(33985, i3, i4), genTextureWithInit(33986, i3, i4), i, i2, true);
        this.mTinyTextureList.add(tinyTextureBuffer);
        return tinyTextureBuffer;
    }

    public TinyTextureBuffer lockTexture(int i, int i2) {
        this.mThreadChecker.checkIsOnValidThread();
        if (this.mReleased) {
            return null;
        }
        int iAlign = align(i, 4);
        for (TinyTextureBuffer tinyTextureBuffer : this.mTinyTextureList) {
            if (tinyTextureBuffer.width == iAlign && tinyTextureBuffer.height == i2 && !tinyTextureBuffer.locked) {
                tinyTextureBuffer.locked = true;
                return tinyTextureBuffer;
            }
        }
        return createTextureWithSize(iAlign, i2);
    }

    private int genTextureWithInit(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glActiveTexture(i);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6409, i2, i3, 0, 6409, 5121, null);
        return iArr[0];
    }

    public static class TinyTextureBuffer {
        public int height;
        public boolean locked;
        public int[] textures;
        public int width;

        public TinyTextureBuffer(int i, int i2, int i3, int i4, int i5, boolean z) {
            this.textures = new int[]{i, i2, i3};
            this.width = i4;
            this.height = i5;
            this.locked = z;
        }
    }
}
