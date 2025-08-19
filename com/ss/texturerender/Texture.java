package com.ss.texturerender;

import android.opengl.GLES20;
import android.util.AndroidRuntimeException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes47.dex */
public class Texture implements ITexture {
    public final String TAG;
    public int mForbidTextureReuse;
    public ReentrantLock mLock;
    public IRef mRef;
    public int mTexTarget;
    public int mTexType;
    public int mTextureId;
    public OnTextureReturnListener mTextureReturnListener;

    public interface OnTextureReturnListener {
        void onTextureReturn(ITexture iTexture);
    }

    public int getForbidTextureReuse() {
        return this.mForbidTextureReuse;
    }

    @Override // com.ss.texturerender.ITexture
    public int getTexTarget() {
        return this.mTexTarget;
    }

    public String toString() {
        return this.TAG;
    }

    @Override // com.ss.texturerender.IRef
    public int refCnt() {
        return this.mRef.refCnt();
    }

    @Override // com.ss.texturerender.ITexture
    public void unlock() {
        this.mLock.unlock();
    }

    @Override // com.ss.texturerender.IRef
    public int addRef() {
        int iAddRef = this.mRef.addRef();
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add ref ");
        sb.append(iAddRef);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        return iAddRef;
    }

    @Override // com.ss.texturerender.ITexture
    public int lock() {
        if (!this.mLock.isHeldByCurrentThread()) {
            this.mLock.lock();
            return this.mTextureId;
        }
        throw new AndroidRuntimeException("Dead lock!!");
    }

    @Override // com.ss.texturerender.IRef
    public int decRef() {
        int iDecRef = this.mRef.decRef();
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dec ref ");
        sb.append(iDecRef);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        if (iDecRef == 1) {
            this.mTextureReturnListener.onTextureReturn(this);
            return 0;
        }
        if (iDecRef >= 1) {
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reference idx ");
        sb2.append(iDecRef - 1);
        sb2.append(" app abort!!");
        throw new RuntimeException(new Exception(StringBuilderCache.release(sb2)));
    }

    public void release() {
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release = ");
        sb.append(this.mTextureId);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        lock();
        GLES20.glDeleteTextures(1, new int[]{this.mTextureId}, 0);
        unlock();
        int i2 = this.mTexType;
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("release end = ");
        sb2.append(this.mTextureId);
        TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
    }

    public void setForbidTextureReuse(int i) {
        int i2 = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setForbidTextureReuse: ");
        sb.append(i);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        this.mForbidTextureReuse = i;
    }

    @Override // com.ss.texturerender.ITexture
    public int tryLock(int i) {
        int i2 = -1;
        try {
            if (this.mLock.tryLock(i, TimeUnit.MILLISECONDS)) {
                i2 = this.mTextureId;
                return i2;
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.Texture", "trloc2", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        return i2;
    }

    public Texture(int i, int i2, OnTextureReturnListener onTextureReturnListener, int i3) {
        this.mTexType = -1;
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        this.mTexType = i3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new texture = ");
        sb.append(i);
        TextureRenderLog.i(i3, logTag, StringBuilderCache.release(sb));
        this.mTextureId = i;
        this.mTextureReturnListener = onTextureReturnListener;
        this.mRef = new Ref();
        this.mLock = new ReentrantLock();
        this.mTexTarget = i2;
    }
}
