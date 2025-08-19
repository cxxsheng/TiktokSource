package com.ss.bytertc.ktv;

import com.ss.bytertc.engine.BuildConfig;
import com.ss.bytertc.engine.NativeKTVManagerFunctions;
import com.ss.bytertc.engine.handler.KTVManagerEventHandler;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.ktv.data.DownloadLyricType;
import com.ss.bytertc.ktv.data.MusicFilterType;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class KTVManagerImpl extends IKTVManager {
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public KTVManagerEventHandler mKTVManagerEventHandler;
    public KTVPlayerImpl mKTVPlayer;
    public long mNativeKTVManager;
    public long mNativeKTVManagerEventHandlerPtr;
    public final ReentrantReadWriteLock mReadWriteLock;

    public IKTVManagerEventHandler getHandler() {
        return this.mKTVManagerEventHandler.getKTVHandler();
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public void clearCache() {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeKTVManager == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, clearCache failed.");
            }
            NativeKTVManagerFunctions.nativeClearCache(this.mNativeKTVManager);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void destroy() {
        KTVPlayerImpl kTVPlayerImpl = this.mKTVPlayer;
        if (kTVPlayerImpl != null) {
            kTVPlayerImpl.destroy();
            this.mKTVPlayer = null;
        }
        long j = this.mNativeKTVManagerEventHandlerPtr;
        if (j != 0) {
            NativeKTVManagerFunctions.nativeReleaseKTVManagerEventHandler(j);
            this.mNativeKTVManagerEventHandlerPtr = 0L;
        }
        this.mKTVManagerEventHandler = null;
        this.mJniWriteLock.lock();
        try {
            this.mNativeKTVManager = 0L;
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public IKTVPlayer getKTVPlayer() {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeKTVManager == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, getKTVPlayer failed.");
            }
            KTVPlayerImpl kTVPlayerImpl = this.mKTVPlayer;
            if (kTVPlayerImpl != null) {
                return kTVPlayerImpl;
            }
            long jNativeGetKTVPlayer = NativeKTVManagerFunctions.nativeGetKTVPlayer(this.mNativeKTVManager);
            if (jNativeGetKTVPlayer == 0) {
                LogUtil.e("KTVManagerImpl", "native nativeKTVPlayer is invalid, getKTVPlayer failed.");
                this.mJniReadLock.unlock();
                return null;
            }
            KTVPlayerImpl kTVPlayerImpl2 = new KTVPlayerImpl(jNativeGetKTVPlayer);
            this.mKTVPlayer = kTVPlayerImpl2;
            return kTVPlayerImpl2;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public KTVManagerImpl(long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNativeKTVManager = j;
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public void cancelDownload(int i) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeKTVManager == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, downloadLyric failed.");
            }
            NativeKTVManagerFunctions.nativeCancelDownload(this.mNativeKTVManager, i);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public int downloadMidi(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVManager;
            if (j == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, downloadMidi failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeKTVManagerFunctions.nativeDownloadMidi(j, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public int downloadMusic(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVManager;
            if (j == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, downloadMusic failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeKTVManagerFunctions.nativeDownloadMusic(j, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public void getMusicDetail(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVManager;
            if (j == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, getMusicDetail failed.");
            } else {
                NativeKTVManagerFunctions.nativeGetMusicDetail(j, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public void setKTVManagerEventHandler(IKTVManagerEventHandler iKTVManagerEventHandler) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeKTVManager == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, setKTVManagerEventHandler failed.");
                return;
            }
            KTVManagerEventHandler kTVManagerEventHandler = new KTVManagerEventHandler(iKTVManagerEventHandler);
            this.mKTVManagerEventHandler = kTVManagerEventHandler;
            long j = this.mNativeKTVManagerEventHandlerPtr;
            this.mNativeKTVManagerEventHandlerPtr = NativeKTVManagerFunctions.nativeSetKTVManagerEventHandler(this.mNativeKTVManager, kTVManagerEventHandler);
            if (j != 0) {
                NativeKTVManagerFunctions.nativeReleaseKTVManagerEventHandler(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public void setMaxCacheSize(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVManager;
            if (j == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, setMaxCacheSize failed.");
            } else {
                NativeKTVManagerFunctions.nativeSetMaxCacheSize(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    private int calculateMusicFilterValue(MusicFilterType[] musicFilterTypeArr) {
        int length;
        if (musicFilterTypeArr != null && (length = musicFilterTypeArr.length) != 0) {
            if (length == 1) {
                return musicFilterTypeArr[0].value();
            }
            int iValue = musicFilterTypeArr[0].value();
            for (MusicFilterType musicFilterType : musicFilterTypeArr) {
                if (iValue == MusicFilterType.NONE.value()) {
                    if (!BuildConfig.DEBUG) {
                        LogUtil.e("KTVManagerImpl", "types contains 'MUSIC_FILTER_TYPE_NONE' and other");
                        return -1;
                    }
                    throw new IllegalArgumentException("types contains 'MUSIC_FILTER_TYPE_NONE' and other");
                }
                iValue |= musicFilterType.value();
            }
            return iValue;
        }
        return MusicFilterType.NONE.value();
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public int downloadLyric(String str, DownloadLyricType downloadLyricType) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeKTVManager;
            if (j == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, downloadLyric failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeKTVManagerFunctions.nativeDownloadLyric(j, str, downloadLyricType.value());
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public void getHotMusic(List<String> list, MusicFilterType[] musicFilterTypeArr) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeKTVManager == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, getHotMusic failed.");
            } else {
                int iCalculateMusicFilterValue = calculateMusicFilterValue(musicFilterTypeArr);
                if (iCalculateMusicFilterValue != -1) {
                    String[] strArr = new String[list.size()];
                    list.toArray(strArr);
                    NativeKTVManagerFunctions.nativeGetHotMusic(this.mNativeKTVManager, strArr, iCalculateMusicFilterValue);
                }
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public void getMusicList(int i, int i2, MusicFilterType[] musicFilterTypeArr) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeKTVManager == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, getMusicList failed.");
            } else {
                int iCalculateMusicFilterValue = calculateMusicFilterValue(musicFilterTypeArr);
                if (iCalculateMusicFilterValue != -1) {
                    NativeKTVManagerFunctions.nativeGetMusicList(this.mNativeKTVManager, i, i2, iCalculateMusicFilterValue);
                }
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManager
    public void searchMusic(String str, int i, int i2, MusicFilterType[] musicFilterTypeArr) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeKTVManager == 0) {
                LogUtil.e("KTVManagerImpl", "native KTVManagerImpl is invalid, searchMusic failed.");
            } else {
                int iCalculateMusicFilterValue = calculateMusicFilterValue(musicFilterTypeArr);
                if (iCalculateMusicFilterValue != -1) {
                    NativeKTVManagerFunctions.nativeSearchMusic(this.mNativeKTVManager, str, i, i2, iCalculateMusicFilterValue);
                }
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
