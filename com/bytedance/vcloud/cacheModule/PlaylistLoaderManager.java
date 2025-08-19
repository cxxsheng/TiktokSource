package com.bytedance.vcloud.cacheModule;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.cacheModule.CacheFileManager;
import com.bytedance.vcloud.cacheModule.PlaylistLoader;
import com.bytedance.vcloud.cacheModule.info.MasterPlaylist;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes49.dex */
public class PlaylistLoaderManager {
    public static final String TAG = "PlaylistLoaderManager";
    public static final CacheFileManager.CacheFileType PRELOAD_FILE = CacheFileManager.CacheFileType.Preload;
    public final Map<String, PlaylistLoader> mPreloaders = new HashMap();
    public final Object mLock = new Object();
    public final List<PlaylistLoader.ILoaderListener> mListeners = new ArrayList();
    public PlaylistLoader.OnMasterPlaylistListener mMasterPlaylistListener = null;

    public static class PlaylistLoaderMangerInner {
        public static final PlaylistLoaderManager sInstance = new PlaylistLoaderManager();
    }

    public static PlaylistLoaderManager getInstance() {
        return PlaylistLoaderMangerInner.sInstance;
    }

    public PlaylistLoader.OnMasterPlaylistListener getOnMasterPlaylistListener() {
        return this.mMasterPlaylistListener;
    }

    public void clearAllPlaylistCache() {
        CacheFileManager.clearAllPlaylistCache(PRELOAD_FILE);
    }

    public long getAllCacheSize() {
        return CacheFileManager.getAllPlaylistCacheSize(PRELOAD_FILE);
    }

    public void cancelAll() {
        synchronized (this.mLock) {
            Iterator<String> it = this.mPreloaders.keySet().iterator();
            while (it.hasNext()) {
                this.mPreloaders.get(it.next()).cancel();
            }
        }
    }

    public void setOnMasterPlaylistListener(PlaylistLoader.OnMasterPlaylistListener onMasterPlaylistListener) {
        this.mMasterPlaylistListener = onMasterPlaylistListener;
    }

    public void addLoaderListener(PlaylistLoader.ILoaderListener iLoaderListener) {
        if (iLoaderListener != null) {
            this.mListeners.add(iLoaderListener);
        }
    }

    public long getCacheSize(String str) {
        return CacheFileManager.getCacheSize(str, PRELOAD_FILE);
    }

    public void removeLoaderListener(PlaylistLoader.ILoaderListener iLoaderListener) {
        if (iLoaderListener != null) {
            this.mListeners.remove(iLoaderListener);
        }
    }

    public boolean isCacheKey(String str) {
        boolean zIsCacheKey = CacheFileManager.isCacheKey(str, PRELOAD_FILE);
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCacheKey : fileKey = ");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(zIsCacheKey);
        CmLog.d(str2, StringBuilderCache.release(sb));
        return zIsCacheKey;
    }

    public boolean removeFileCache(String str) {
        PlaylistLoader playlistLoader;
        synchronized (this.mLock) {
            Iterator<String> it = this.mPreloaders.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    playlistLoader = this.mPreloaders.get(it.next());
                    if (playlistLoader.isMyKey(str)) {
                        break;
                    }
                } else {
                    playlistLoader = null;
                    break;
                }
            }
        }
        if (playlistLoader != null) {
            return false;
        }
        CacheFileManager.removeFileCache(str, PRELOAD_FILE);
        return true;
    }

    public void cancel(String str) {
        PlaylistLoader playlistLoader;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel : fileKey = ");
        sb.append(str);
        CmLog.d(str2, StringBuilderCache.release(sb));
        synchronized (this.mLock) {
            Iterator<String> it = this.mPreloaders.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    playlistLoader = this.mPreloaders.get(it.next());
                    if (playlistLoader.isMyKey(str)) {
                        break;
                    }
                } else {
                    playlistLoader = null;
                    break;
                }
            }
        }
        if (playlistLoader != null) {
            String str3 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cancel : playlistLoader = ");
            sb2.append(str);
            CmLog.d(str3, StringBuilderCache.release(sb2));
            playlistLoader.cancel();
        }
    }

    public void preloadSource(String str, long j) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadSource : url = ");
        sb.append(str);
        CmLog.d(str2, StringBuilderCache.release(sb));
        synchronized (this.mLock) {
            if (this.mPreloaders.containsKey(str)) {
                return;
            }
            PlaylistLoader playlistLoader = new PlaylistLoader(str, j);
            this.mPreloaders.put(str, playlistLoader);
            playlistLoader.setLoaderListener(new PlaylistLoader.ILoaderListener() { // from class: com.bytedance.vcloud.cacheModule.PlaylistLoaderManager.1
                @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
                public void onStart(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                    Iterator<PlaylistLoader.ILoaderListener> it = PlaylistLoaderManager.this.mListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onStart(str3, aVMDLDataLoaderNotifyInfo);
                    }
                }

                @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
                public void onCancel(String str3, String str4) {
                    PlaylistLoader playlistLoaderRemove;
                    synchronized (PlaylistLoaderManager.this.mLock) {
                        if (PlaylistLoaderManager.this.mPreloaders.containsKey(str4)) {
                            playlistLoaderRemove = PlaylistLoaderManager.this.mPreloaders.remove(str4);
                        } else {
                            playlistLoaderRemove = null;
                        }
                    }
                    if (playlistLoaderRemove != null) {
                        playlistLoaderRemove.release();
                    }
                    Iterator<PlaylistLoader.ILoaderListener> it = PlaylistLoaderManager.this.mListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onCancel(str3, str4);
                    }
                }

                @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
                public void onCompleted(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                    PlaylistLoader playlistLoaderRemove;
                    synchronized (PlaylistLoaderManager.this.mLock) {
                        if (PlaylistLoaderManager.this.mPreloaders.containsKey(str3)) {
                            playlistLoaderRemove = PlaylistLoaderManager.this.mPreloaders.remove(str3);
                        } else {
                            playlistLoaderRemove = null;
                        }
                    }
                    if (playlistLoaderRemove != null) {
                        playlistLoaderRemove.release();
                    }
                    Iterator<PlaylistLoader.ILoaderListener> it = PlaylistLoaderManager.this.mListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onCompleted(str3, aVMDLDataLoaderNotifyInfo);
                    }
                }

                @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
                public void onError(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                    PlaylistLoader playlistLoaderRemove;
                    synchronized (PlaylistLoaderManager.this.mLock) {
                        if (PlaylistLoaderManager.this.mPreloaders.containsKey(str3)) {
                            playlistLoaderRemove = PlaylistLoaderManager.this.mPreloaders.remove(str3);
                        } else {
                            playlistLoaderRemove = null;
                        }
                    }
                    if (playlistLoaderRemove != null) {
                        playlistLoaderRemove.release();
                    }
                    Iterator<PlaylistLoader.ILoaderListener> it = PlaylistLoaderManager.this.mListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onError(str3, aVMDLDataLoaderNotifyInfo);
                    }
                }
            });
            playlistLoader.setOnMasterPlaylistListener(new PlaylistLoader.OnMasterPlaylistListener() { // from class: com.bytedance.vcloud.cacheModule.PlaylistLoaderManager.2
                @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.OnMasterPlaylistListener
                public List<PlaylistLoader.PreloadUrlInfo> onSelectPreloadUrls(MasterPlaylist masterPlaylist) {
                    PlaylistLoader.OnMasterPlaylistListener onMasterPlaylistListener = PlaylistLoaderManager.this.mMasterPlaylistListener;
                    if (onMasterPlaylistListener == null) {
                        return null;
                    }
                    return onMasterPlaylistListener.onSelectPreloadUrls(masterPlaylist);
                }
            });
            playlistLoader.preload();
        }
    }

    public boolean onPreloadStatusChanged(String str, PlaylistLoader.LoadStatus loadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreloadStatusChanged : fileKey = ");
        sb.append(str);
        sb.append(", status = ");
        sb.append(loadStatus.name());
        CmLog.d(str2, StringBuilderCache.release(sb));
        synchronized (this.mLock) {
            Iterator<String> it = this.mPreloaders.keySet().iterator();
            while (it.hasNext()) {
                PlaylistLoader playlistLoader = this.mPreloaders.get(it.next());
                if (playlistLoader.isMyKey(str)) {
                    return playlistLoader.processStatusChange(str, loadStatus, aVMDLDataLoaderNotifyInfo);
                }
            }
            return false;
        }
    }
}
