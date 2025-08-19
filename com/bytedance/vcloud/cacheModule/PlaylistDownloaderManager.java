package com.bytedance.vcloud.cacheModule;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.cacheModule.CacheFileManager;
import com.bytedance.vcloud.cacheModule.PlaylistDownloader;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes49.dex */
public class PlaylistDownloaderManager {
    public static final String TAG = "PlaylistDownloaderManager";
    public static final CacheFileManager.CacheFileType DOWNLOAD_FILE = CacheFileManager.CacheFileType.Download;
    public final Map<String, PlaylistDownloader> mDownloaders = new HashMap();
    public final Object mLock = new Object();
    public final List<PlaylistDownloader.IDownloadListener> mListeners = new ArrayList();

    public static class PlaylistDownloaderMangerInner {
        public static final PlaylistDownloaderManager sInstance = new PlaylistDownloaderManager();
    }

    public static PlaylistDownloaderManager getInstance() {
        return PlaylistDownloaderMangerInner.sInstance;
    }

    public void clearAllPlaylistCache() {
        CacheFileManager.clearAllPlaylistCache(DOWNLOAD_FILE);
    }

    public long getAllCacheSize() {
        return CacheFileManager.getAllPlaylistCacheSize(DOWNLOAD_FILE);
    }

    public void cancelAll() {
        synchronized (this.mLock) {
            Iterator<String> it = this.mDownloaders.keySet().iterator();
            while (it.hasNext()) {
                this.mDownloaders.get(it.next()).cancel();
            }
        }
    }

    public void addLoaderListener(PlaylistDownloader.IDownloadListener iDownloadListener) {
        if (iDownloadListener != null) {
            this.mListeners.add(iDownloadListener);
        }
    }

    public long getCacheSize(String str) {
        return CacheFileManager.getCacheSize(str, DOWNLOAD_FILE);
    }

    public void removeLoaderListener(PlaylistDownloader.IDownloadListener iDownloadListener) {
        if (iDownloadListener != null) {
            this.mListeners.remove(iDownloadListener);
        }
    }

    public void downloadSource(String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadSource : url = ");
        sb.append(str);
        CmLog.d(str2, StringBuilderCache.release(sb));
        if (this.mDownloaders.containsKey(str)) {
            return;
        }
        PlaylistDownloader playlistDownloader = new PlaylistDownloader(str);
        this.mDownloaders.put(str, playlistDownloader);
        playlistDownloader.setLoaderListener(new PlaylistDownloader.IDownloadListener() { // from class: com.bytedance.vcloud.cacheModule.PlaylistDownloaderManager.1
            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onProgress(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                Iterator<PlaylistDownloader.IDownloadListener> it = PlaylistDownloaderManager.this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().onProgress(str3, aVMDLDataLoaderNotifyInfo);
                }
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onStart(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                Iterator<PlaylistDownloader.IDownloadListener> it = PlaylistDownloaderManager.this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().onStart(str3, aVMDLDataLoaderNotifyInfo);
                }
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onCancel(String str3, String str4) {
                PlaylistDownloader playlistDownloaderRemove;
                synchronized (PlaylistDownloaderManager.this.mLock) {
                    if (PlaylistDownloaderManager.this.mDownloaders.containsKey(str4)) {
                        playlistDownloaderRemove = PlaylistDownloaderManager.this.mDownloaders.remove(str4);
                    } else {
                        playlistDownloaderRemove = null;
                    }
                }
                if (playlistDownloaderRemove != null) {
                    playlistDownloaderRemove.release();
                }
                Iterator<PlaylistDownloader.IDownloadListener> it = PlaylistDownloaderManager.this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().onCancel(str3, str4);
                }
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onCompleted(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                PlaylistDownloader playlistDownloaderRemove;
                synchronized (PlaylistDownloaderManager.this.mLock) {
                    if (PlaylistDownloaderManager.this.mDownloaders.containsKey(str3)) {
                        playlistDownloaderRemove = PlaylistDownloaderManager.this.mDownloaders.remove(str3);
                    } else {
                        playlistDownloaderRemove = null;
                    }
                }
                if (playlistDownloaderRemove != null) {
                    playlistDownloaderRemove.release();
                }
                Iterator<PlaylistDownloader.IDownloadListener> it = PlaylistDownloaderManager.this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().onCompleted(str3, aVMDLDataLoaderNotifyInfo);
                }
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onError(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                PlaylistDownloader playlistDownloaderRemove;
                synchronized (PlaylistDownloaderManager.this.mLock) {
                    if (PlaylistDownloaderManager.this.mDownloaders.containsKey(str3)) {
                        playlistDownloaderRemove = PlaylistDownloaderManager.this.mDownloaders.remove(str3);
                    } else {
                        playlistDownloaderRemove = null;
                    }
                }
                if (playlistDownloaderRemove != null) {
                    playlistDownloaderRemove.release();
                }
                Iterator<PlaylistDownloader.IDownloadListener> it = PlaylistDownloaderManager.this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().onError(str3, aVMDLDataLoaderNotifyInfo);
                }
            }
        });
        playlistDownloader.download();
    }

    public boolean isHlsDownloadKey(String str) {
        boolean zIsCacheKey = CacheFileManager.isCacheKey(str, DOWNLOAD_FILE);
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHlsDownloadKey, fileKey = ");
        sb.append(str);
        sb.append(" : ");
        sb.append(zIsCacheKey);
        CmLog.d(str2, StringBuilderCache.release(sb));
        return zIsCacheKey;
    }

    public boolean removeDownloadFile(String str) {
        PlaylistDownloader playlistDownloader;
        synchronized (this.mLock) {
            Iterator<String> it = this.mDownloaders.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    playlistDownloader = this.mDownloaders.get(it.next());
                    if (playlistDownloader.isMyKey(str)) {
                        break;
                    }
                } else {
                    playlistDownloader = null;
                    break;
                }
            }
        }
        if (playlistDownloader != null) {
            return false;
        }
        CacheFileManager.removeFileCache(str, DOWNLOAD_FILE);
        return true;
    }

    public void cancel(String str) {
        PlaylistDownloader playlistDownloader;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel : fileKey = ");
        sb.append(str);
        CmLog.d(str2, StringBuilderCache.release(sb));
        synchronized (this.mLock) {
            Iterator<String> it = this.mDownloaders.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    playlistDownloader = this.mDownloaders.get(it.next());
                    if (playlistDownloader.isMyKey(str) && !playlistDownloader.isTsFileKey(str) && !playlistDownloader.isMediaFileKey(str)) {
                        break;
                    }
                } else {
                    playlistDownloader = null;
                    break;
                }
            }
        }
        if (playlistDownloader != null) {
            String str3 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cancel : playlistDownloader = ");
            sb2.append(str);
            CmLog.d(str3, StringBuilderCache.release(sb2));
            playlistDownloader.cancel();
        }
    }

    public boolean onDownloadStatusChanged(String str, PlaylistDownloader.DownloadStatus downloadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadStatusChanged : fileKey = ");
        sb.append(str);
        sb.append(", status = ");
        sb.append(downloadStatus.name());
        CmLog.d(str2, StringBuilderCache.release(sb));
        synchronized (this.mLock) {
            Iterator<String> it = this.mDownloaders.keySet().iterator();
            while (it.hasNext()) {
                PlaylistDownloader playlistDownloader = this.mDownloaders.get(it.next());
                if (playlistDownloader.isMyKey(str)) {
                    return playlistDownloader.processStatusChange(str, downloadStatus, aVMDLDataLoaderNotifyInfo);
                }
            }
            return false;
        }
    }
}
