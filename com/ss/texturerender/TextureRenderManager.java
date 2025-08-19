package com.ss.texturerender;

import android.content.Context;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.os.Bundle;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.modeldownload.ModelDownloadInfo;
import com.ss.texturerender.modeldownload.ModelDownloadTaskEnum;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes47.dex */
public class TextureRenderManager {
    public static TextureRenderManager mManager;
    public boolean mAsyncRelaseSurfaceTexture;
    public Context mContext;
    public boolean mEnableBmfOrLensAsyncInit;
    public boolean mEnableSetTRThreadPriority;
    public int mTRThreadPriority;
    public int mUpdateSurfaceWaitTimeOut = 100;
    public final String TAG = TextureRenderLog.getLogTag(this);
    public List<TextureRenderer> mRenderers = new ArrayList();
    public ReentrantLock mListLock = new ReentrantLock();
    public ReadWriteLock mRwLock = new ReentrantReadWriteLock();
    public Map<ModelDownloadTaskEnum, ModelDownloadInfo> mModelDownloadTaskMap = new HashMap();
    public String mTextureError = null;

    public Context getContext() {
        return this.mContext;
    }

    public boolean getEnableBmfOrLensAsyncInit() {
        return this.mEnableBmfOrLensAsyncInit;
    }

    public boolean getEnableSetTRThreadPriority() {
        return this.mEnableSetTRThreadPriority;
    }

    public String getTextureError() {
        return this.mTextureError;
    }

    public int getTrThreadPriority() {
        return this.mTRThreadPriority;
    }

    public int getUpdateSurfaceWaitTimeOut() {
        return this.mUpdateSurfaceWaitTimeOut;
    }

    public boolean isAsyncRelaseSurfaceTexture() {
        return this.mAsyncRelaseSurfaceTexture;
    }

    public synchronized void release() {
        releaseRenderers();
        mManager = null;
    }

    public static synchronized TextureRenderManager getManager() {
        if (mManager == null) {
            mManager = new TextureRenderManager();
        }
        return mManager;
    }

    private void releaseRenderers() {
        if (this.mRenderers.size() == 0) {
            return;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (it.hasNext()) {
            TextureRenderer next = it.next();
            int iTexType = next.texType();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render = ");
            sb.append(next);
            sb.append(", call release");
            TextureRenderLog.i(iTexType, str, StringBuilderCache.release(sb));
            next.release();
            it.remove();
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("release : remove render =");
            sb2.append(next);
            sb2.append("size = ");
            sb2.append(this.mRenderers.size());
            TextureRenderLog.i(iTexType, str2, StringBuilderCache.release(sb2));
        }
        this.mListLock.unlock();
    }

    public void releaseAllEffectNodes() {
        if (this.mRenderers.size() == 0) {
            return;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        Bundle bundle = new Bundle();
        bundle.putInt("action", 32);
        bundle.putInt("effect_type", 31);
        TextureRenderer next = null;
        while (it.hasNext()) {
            next = it.next();
            int iTexType = next.texType();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render = ");
            sb.append(next);
            sb.append(", call release nodes");
            TextureRenderLog.i(iTexType, str, StringBuilderCache.release(sb));
            next.sendMessage(36, bundle);
        }
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("releaseAllEffectNodes end,");
        sb2.append(next);
        sb2.append("size = ");
        sb2.append(this.mRenderers.size());
        TextureRenderLog.i(-1, str2, StringBuilderCache.release(sb2));
        this.mListLock.unlock();
    }

    public void setAsyncRelaseSurfaceTexture(boolean z) {
        this.mAsyncRelaseSurfaceTexture = z;
    }

    public void setEnableBmfOrLensAsyncInit(boolean z) {
        this.mEnableBmfOrLensAsyncInit = z;
    }

    public void setEnableSetTRThreadPriority(boolean z) {
        this.mEnableSetTRThreadPriority = z;
    }

    public void setTrThreadPriority(int i) {
        this.mTRThreadPriority = i;
    }

    public void setUpdateSurfaceWaitTimeOut(int i) {
        this.mUpdateSurfaceWaitTimeOut = i;
    }

    public void setVRDeviceType(int i) {
        DeviceManager.setDeviceType(i);
    }

    public void setContext(Context context) {
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
    }

    public ModelDownloadInfo getModelDownloadInfo(ModelDownloadTaskEnum modelDownloadTaskEnum) {
        this.mRwLock.readLock().lock();
        ModelDownloadInfo modelDownloadInfo = null;
        try {
            Map<ModelDownloadTaskEnum, ModelDownloadInfo> map = this.mModelDownloadTaskMap;
            if (map != null && map.containsKey(modelDownloadTaskEnum)) {
                modelDownloadInfo = this.mModelDownloadTaskMap.get(modelDownloadTaskEnum);
            }
        } finally {
            try {
                return modelDownloadInfo;
            } finally {
            }
        }
        return modelDownloadInfo;
    }

    public synchronized boolean isSRRenderAvaiable(int i) {
        boolean z = false;
        if (this.mRenderers.size() == 0) {
            return false;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TextureRenderer next = it.next();
            if (next.getEffectConfig().isOpenSR() && next.texType() == i && (next.texType() & 4) == 0) {
                z = true;
                break;
            }
        }
        this.mListLock.unlock();
        return z;
    }

    public boolean clearSurface(Surface surface, boolean z) {
        return clearSurface(surface, z, null, null);
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i) {
        return genRenderSurface(effectConfig, i, null, null, false);
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i) {
        return genAvaiableSurface(effectConfig, i, (EGLContext) null, (EGLConfig) null);
    }

    public synchronized boolean isEffectAvailable(EffectConfig effectConfig, int i) {
        boolean z = false;
        if (this.mRenderers.size() == 0) {
            return false;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TextureRenderer next = it.next();
            if (next.getEffectConfig().isSubSet(effectConfig) && next.texType() == i && (next.texType() & 4) == 0) {
                z = true;
                break;
            }
        }
        this.mListLock.unlock();
        return z;
    }

    public synchronized VideoSurface genAvaiableSurface(boolean z, int i) {
        EffectConfig effectConfig;
        effectConfig = new EffectConfig(i);
        effectConfig.setOpenSR(z);
        return genAvaiableSurface(effectConfig, i);
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i, boolean z) {
        return genAvaiableSurface(effectConfig, i, null, null, z);
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        return genAvaiableSurface(effectConfig, i, null, null, false);
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        return genRenderSurface(effectConfig, i, null, null, false);
    }

    public boolean clearSurface(Surface surface, boolean z, EGLContext eGLContext, EGLConfig eGLConfig) throws NoSuchMethodException, SecurityException {
        if (surface == null) {
            TextureRenderLog.e(-1, this.TAG, "invalid parameter");
            return false;
        }
        TextureRenderer renderer = getRenderer(new EffectConfig(2), 2, eGLContext, eGLConfig);
        if (renderer == null) {
            TextureRenderLog.e(-1, this.TAG, "couldn't get a renderer return");
            return false;
        }
        return renderer.clearSurface(surface, z);
    }

    public synchronized VideoSurface genAvaiableSurface(boolean z, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        EffectConfig effectConfig;
        effectConfig = new EffectConfig(i);
        effectConfig.setOpenSR(z);
        return genAvaiableSurface(effectConfig, i, eGLContext, eGLConfig);
    }

    public void setModelDownloadInfo(ModelDownloadTaskEnum modelDownloadTaskEnum, int i, float f, int i2) {
        this.mRwLock.writeLock().lock();
        try {
            if (this.mModelDownloadTaskMap != null) {
                this.mModelDownloadTaskMap.put(modelDownloadTaskEnum, new ModelDownloadInfo(i, f, i2));
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private TextureRenderer getRenderer(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig) throws NoSuchMethodException, SecurityException {
        TextureRenderer next;
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (true) {
            next = null;
            if (it.hasNext()) {
                next = it.next();
                if (next.texType() == i) {
                    if (next.getState() >= 1) {
                        break;
                    }
                    int iTexType = next.texType();
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove render =");
                    sb.append(next);
                    sb.append(" state = ");
                    sb.append(next.getState());
                    TextureRenderLog.i(iTexType, str, StringBuilderCache.release(sb));
                    next.release();
                    it.remove();
                }
            } else {
                TextureRenderer textureRendererCreateRender = RenderFactory.createRender(effectConfig, i, eGLContext, eGLConfig, false);
                if (textureRendererCreateRender.getState() != -1) {
                    this.mRenderers.add(textureRendererCreateRender);
                    int iTexType2 = textureRendererCreateRender.texType();
                    String str2 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add render = ");
                    sb2.append(textureRendererCreateRender);
                    sb2.append(", effectconfig= ");
                    sb2.append(effectConfig);
                    sb2.append(", texType =");
                    sb2.append(i);
                    sb2.append(",size = ");
                    sb2.append(this.mRenderers.size());
                    TextureRenderLog.i(iTexType2, str2, StringBuilderCache.release(sb2));
                    next = textureRendererCreateRender;
                } else {
                    this.mTextureError = textureRendererCreateRender.getErrorReason();
                    textureRendererCreateRender.release();
                }
            }
        }
        this.mListLock.unlock();
        return next;
    }

    public synchronized void asyncInitSR(int i, int i2, String str, String str2, String str3) {
        if (isSRRenderAvaiable(i)) {
            return;
        }
        VideoSurface videoSurfaceGenAvaiableSurface = genAvaiableSurface(true, i);
        if (videoSurfaceGenAvaiableSurface != null) {
            videoSurfaceGenAvaiableSurface.setSuperResolutionInitConfig(i2, str, str2, str3);
            videoSurfaceGenAvaiableSurface.release();
        }
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig, boolean z) throws NoSuchMethodException, SecurityException {
        TextureRenderer textureRendererCreateRender = RenderFactory.createRender(effectConfig, i, eGLContext, eGLConfig, z);
        int iTexType = textureRendererCreateRender.texType();
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new TextureRenderer use:");
        sb.append(textureRendererCreateRender);
        TextureRenderLog.i(iTexType, str, StringBuilderCache.release(sb));
        if (textureRendererCreateRender.getState() != -1) {
            VideoSurface videoSurfaceGenOffscreenSurface = textureRendererCreateRender.genOffscreenSurface();
            if (videoSurfaceGenOffscreenSurface == null) {
                this.mTextureError = textureRendererCreateRender.getErrorReason();
                textureRendererCreateRender.release();
                return null;
            }
            this.mListLock.lock();
            this.mRenderers.add(textureRendererCreateRender);
            int iTexType2 = textureRendererCreateRender.texType();
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add render = ");
            sb2.append(textureRendererCreateRender);
            sb2.append(", effectconfig= ");
            sb2.append(effectConfig);
            sb2.append(", texType =");
            sb2.append(i);
            sb2.append(",size = ");
            sb2.append(this.mRenderers.size());
            TextureRenderLog.i(iTexType2, str2, StringBuilderCache.release(sb2));
            this.mListLock.unlock();
            return videoSurfaceGenOffscreenSurface;
        }
        this.mTextureError = textureRendererCreateRender.getErrorReason();
        textureRendererCreateRender.release();
        return null;
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig, boolean z) {
        if (this.mRenderers.size() == 0) {
            return genRenderSurface(effectConfig, i, eGLContext, eGLConfig, z);
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (it.hasNext()) {
            TextureRenderer next = it.next();
            EffectConfig effectConfig2 = next.getEffectConfig();
            int iTexType = next.texType();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tmpConfig: ");
            sb.append(effectConfig2);
            sb.append(", config: ");
            sb.append(effectConfig);
            TextureRenderLog.i(iTexType, str, StringBuilderCache.release(sb));
            if (!effectConfig2.isSubSet(effectConfig)) {
                int iTexType2 = next.texType();
                String str2 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("render type is mis match = ");
                sb2.append(effectConfig2);
                sb2.append(", ");
                sb2.append(effectConfig);
                TextureRenderLog.i(iTexType2, str2, StringBuilderCache.release(sb2));
            } else if (next.texType() != i) {
                int iTexType3 = next.texType();
                String str3 = this.TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tex type is mis match = ");
                sb3.append(next.texType());
                sb3.append(", ");
                sb3.append(i);
                TextureRenderLog.i(iTexType3, str3, StringBuilderCache.release(sb3));
            } else if ((i & 4) == (next.texType() & 4)) {
                int iTexType4 = next.texType();
                String str4 = this.TAG;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("TextureRenderer use:");
                sb4.append(next);
                TextureRenderLog.i(iTexType4, str4, StringBuilderCache.release(sb4));
                VideoSurface videoSurfaceGenOffscreenSurface = next.genOffscreenSurface();
                if (videoSurfaceGenOffscreenSurface == null) {
                    if (next.getState() < 1) {
                        int iTexType5 = next.texType();
                        String str5 = this.TAG;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("remove render =");
                        sb5.append(next);
                        sb5.append(" state = ");
                        sb5.append(next.getState());
                        TextureRenderLog.i(iTexType5, str5, StringBuilderCache.release(sb5));
                        next.release();
                        it.remove();
                    }
                } else {
                    this.mListLock.unlock();
                    return videoSurfaceGenOffscreenSurface;
                }
            } else {
                continue;
            }
        }
        this.mListLock.unlock();
        return genRenderSurface(effectConfig, i, eGLContext, eGLConfig, z);
    }

    public synchronized void asyncInitSR(int i, int i2, String str, String str2, String str3, int i3, int i4) {
        asyncInitSR(i, i2, str, str2, str3, i3, i4, null);
    }

    public synchronized void asyncInitSR(int i, int i2, String str, String str2, String str3, int i3, int i4, String str4) {
        if (isSRRenderAvaiable(i)) {
            return;
        }
        VideoSurface videoSurfaceGenAvaiableSurface = genAvaiableSurface(true, i);
        if (videoSurfaceGenAvaiableSurface != null) {
            videoSurfaceGenAvaiableSurface.setSuperResolutionInitConfig(i2, str, str2, str3, i3, i4, str4);
            videoSurfaceGenAvaiableSurface.release();
        }
    }
}
