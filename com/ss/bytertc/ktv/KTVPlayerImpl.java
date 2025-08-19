package com.ss.bytertc.ktv;

import com.ss.bytertc.engine.NativeKTVPlayerFunctions;
import com.ss.bytertc.engine.handler.KTVPlayEventHandler;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.ktv.data.AudioPlayType;
import com.ss.bytertc.ktv.data.AudioTrackType;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class KTVPlayerImpl extends IKTVPlayer {
    public KTVPlayEventHandler handler;
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public long mNativeKTVPlayer;
    public long mNativePlayerEventHandler;
    public final ReentrantReadWriteLock mReadWriteLock;

    public void destroy() {
        this.mJniWriteLock.lock();
        try {
            long j = this.mNativePlayerEventHandler;
            if (j != 0) {
                NativeKTVPlayerFunctions.nativeReleaseKTVPlayerEventHandler(j);
                this.mNativePlayerEventHandler = 0L;
            }
            this.mNativeKTVPlayer = 0L;
            this.handler = null;
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    public KTVPlayerImpl(long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNativeKTVPlayer = j;
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayer
    public void setPlayerEventHandler(IKTVPlayerEventHandler iKTVPlayerEventHandler) {
        KTVPlayEventHandler kTVPlayEventHandler = new KTVPlayEventHandler(iKTVPlayerEventHandler);
        this.handler = kTVPlayEventHandler;
        long j = this.mNativePlayerEventHandler;
        this.mNativePlayerEventHandler = NativeKTVPlayerFunctions.nativeSetPlayerEventHandler(this.mNativeKTVPlayer, kTVPlayEventHandler);
        if (j != 0) {
            NativeKTVPlayerFunctions.nativeReleaseKTVPlayerEventHandler(j);
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayer
    public void pauseMusic(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVPlayer;
            if (j == 0) {
                LogUtil.e("KTVPlayerImpl", "native mNativeKTVPlayer is invalid, pauseMusic failed.");
            } else {
                NativeKTVPlayerFunctions.nativePauseMusic(j, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayer
    public void resumeMusic(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVPlayer;
            if (j == 0) {
                LogUtil.e("KTVPlayerImpl", "native mNativeKTVPlayer is invalid, resumeMusic failed.");
            } else {
                NativeKTVPlayerFunctions.nativeResumeMusic(j, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayer
    public void stopMusic(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVPlayer;
            if (j == 0) {
                LogUtil.e("KTVPlayerImpl", "native mNativeKTVPlayer is invalid, stopMusic failed.");
            } else {
                NativeKTVPlayerFunctions.nativeStopMusic(j, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayer
    public void switchAudioTrackType(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVPlayer;
            if (j == 0) {
                LogUtil.e("KTVPlayerImpl", "native mNativeKTVPlayer is invalid, switchAudioTrackType failed.");
            } else {
                NativeKTVPlayerFunctions.nativeSwitchAudioTrackType(j, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayer
    public void seekMusic(String str, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVPlayer;
            if (j == 0) {
                LogUtil.e("KTVPlayerImpl", "native mNativeKTVPlayer is invalid, seekMusic failed.");
            } else {
                NativeKTVPlayerFunctions.nativeSeekMusic(j, str, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayer
    public void setMusicPitch(String str, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVPlayer;
            if (j == 0) {
                LogUtil.e("KTVPlayerImpl", "native mNativeKTVPlayer is invalid, setMusicPitch failed.");
            } else {
                NativeKTVPlayerFunctions.nativeSetMusicPitch(j, str, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayer
    public void setMusicVolume(String str, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVPlayer;
            if (j == 0) {
                LogUtil.e("KTVPlayerImpl", "native mNativeKTVPlayer is invalid, setMusicVolume failed.");
            } else {
                NativeKTVPlayerFunctions.nativeSetMusicVolume(j, str, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayer
    public void playMusic(String str, AudioTrackType audioTrackType, AudioPlayType audioPlayType) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVPlayer;
            if (j == 0) {
                LogUtil.e("KTVPlayerImpl", "native mNativeKTVPlayer is invalid, playMusic failed.");
            } else {
                NativeKTVPlayerFunctions.nativePlayMusic(j, str, audioTrackType.value(), audioPlayType.value());
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
