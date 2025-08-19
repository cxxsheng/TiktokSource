package com.ss.bytertc.engine.video;

import com.ss.bytertc.engine.InternalExpressDetectConfig;
import com.ss.bytertc.engine.NativeRTCVideoFunctions;
import com.ss.bytertc.engine.data.VirtualBackgroundSource;
import com.ss.bytertc.engine.handler.RTCFaceDetectionObserver;
import com.ss.bytertc.engine.utils.LogUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class RTCVideoEffect extends IVideoEffect {
    public IFaceDetectionObserver mFaceDetectionObserver;
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public long mNativeEngine;
    public RTCFaceDetectionObserver mRTCFaceDetectionObserver;
    public final ReentrantReadWriteLock mReadWriteLock;

    public IFaceDetectionObserver getFaceDetectionObserver() {
        return this.mFaceDetectionObserver;
    }

    private boolean engineInvalid() {
        if (this.mNativeEngine == 0) {
            return true;
        }
        return false;
    }

    public void destroy() {
        LogUtil.i("RTCVideoEffect", "dispose rtc video effect");
        this.mJniWriteLock.lock();
        try {
            this.mNativeEngine = 0L;
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int disableFaceDetection() {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, registerFaceDetectionObserver failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            this.mFaceDetectionObserver = null;
            return NativeRTCVideoFunctions.nativeDisableFaceDetection(this.mNativeEngine);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int disableVideoEffect() {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, disableVideoEffect failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeDisableVideoEffect(this.mNativeEngine);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int disableVirtualBackground() {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, disableVirtualBackground failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeDisableVirtualBackground(this.mNativeEngine);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int enableVideoEffect() {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, enableVideoEffect failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeEnableVideoEffect2(this.mNativeEngine);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public long getVideoEffectHandle() {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "native engine is invalid, getVideoEffectHandle failed.");
                this.mJniReadLock.unlock();
                return -1006L;
            }
            return NativeRTCVideoFunctions.nativeGetVideoEffectHandle(this.mNativeEngine);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public RTCVideoEffect(long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNativeEngine = j;
        this.mRTCFaceDetectionObserver = new RTCFaceDetectionObserver(this);
        LogUtil.i("RTCVideoEffect", "create rtc video effect");
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int appendEffectNodes(List<String> list) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, appendEffectNodes failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            return NativeRTCVideoFunctions.nativeAppendVideoEffectNodes(this.mNativeEngine, strArr);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int applyStickerEffect(String str) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "native engine is invalid, applyStickerEffect failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeApplyStickerEffect(this.mNativeEngine, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int getGestureRegistered(EffectTouchGesture effectTouchGesture) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, getGestureRegistered failed.");
                this.mJniReadLock.unlock();
                return -10086;
            }
            return NativeRTCVideoFunctions.nativeGetGestureRegistered(this.mNativeEngine, effectTouchGesture.getValue());
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int removeEffectNodes(List<String> list) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, removeEffectNodes failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            return NativeRTCVideoFunctions.nativeRemoveVideoEffectNodes(this.mNativeEngine, strArr);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int setColorFilter(String str) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, setColorFilter failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeSetVideoEffectColorFilter(this.mNativeEngine, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int setColorFilterIntensity(float f) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, setColorFilterIntensity failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeSetVideoEffectColorFilterIntensity(this.mNativeEngine, f);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int setVideoEffectExpressionDetect(VideoEffectExpressionConfig videoEffectExpressionConfig) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, setVideoEffectExpressionDetect failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeSetVideoEffectExpressionDetect(this.mNativeEngine, new InternalExpressDetectConfig(videoEffectExpressionConfig));
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int setEffectNodes(List<String> list) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, setEffectNodes failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            if (list == null) {
                LogUtil.w("RTCVideoEffect", "effect_nodes is null, setting empty effect nodes.");
                list = new ArrayList<>();
            }
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            return NativeRTCVideoFunctions.nativeSetVideoEffectNodes(this.mNativeEngine, strArr);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int getSuspendGestureRecognizer(EffectTouchGesture effectTouchGesture, boolean z) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, getSuspendGestureRecognizer failed.");
                this.mJniReadLock.unlock();
                return -10086;
            }
            return NativeRTCVideoFunctions.nativeGetSuspendGestureRecognizer(this.mNativeEngine, effectTouchGesture.getValue(), z);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int initCVResource(String str, String str2) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, initCVResource failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeInitCVResource(this.mNativeEngine, str, str2);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int setAlgoModelResourceFinder(long j, long j2) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, setAlgoModelResourceFinder failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeSetVideoEffectAlgoModelResourceFinder(this.mNativeEngine, j, j2);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int enableVirtualBackground(String str, VirtualBackgroundSource virtualBackgroundSource) {
        String str2;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, enableVirtualBackground failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            if (virtualBackgroundSource == null || (str2 = virtualBackgroundSource.sourcePath) == null) {
                str2 = "";
            }
            return NativeRTCVideoFunctions.nativeEnableVirtualBackground(this.mNativeEngine, str, virtualBackgroundSource.sourceType.ordinal(), virtualBackgroundSource.sourceColor, str2);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int enableFaceDetection(IFaceDetectionObserver iFaceDetectionObserver, int i, String str) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, registerFaceDetectionObserver failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            this.mFaceDetectionObserver = iFaceDetectionObserver;
            return NativeRTCVideoFunctions.nativeEnableFaceDetection(this.mNativeEngine, this.mRTCFaceDetectionObserver, i, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int updateEffectNode(String str, String str2, float f) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, updateEffectNode failed.");
                this.mJniReadLock.unlock();
                return -1006;
            }
            return NativeRTCVideoFunctions.nativeUpdateVideoEffectNode(this.mNativeEngine, str, str2, f);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.video.IVideoEffect
    public int setVideoEffectTouchEvent(int i, float f, float f2, float f3, float f4, EffectTouchType effectTouchType, int i2) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RTCVideoEffect", "invalid, setVideoEffectTouchEvent failed.");
                this.mJniReadLock.unlock();
                return -10086;
            }
            return NativeRTCVideoFunctions.nativeSetVideoEffectTouchEvent(this.mNativeEngine, i, f, f2, f3, f4, effectTouchType.ordinal(), i2);
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
