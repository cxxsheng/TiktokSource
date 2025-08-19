package com.bytedance.vcloud.cacheModule;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.cacheModule.CacheFileManager;
import com.bytedance.vcloud.cacheModule.info.MasterPlaylist;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes49.dex */
public class PlaylistDownloaderItem {
    public static final String TAG = "PlaylistDownloaderItem";
    public long nativeHandler;

    public enum PlayListType {
        Unknown,
        MasterPlaylist,
        Live,
        Vod,
        Event
    }

    private native void _allDownloadCompleted(long j);

    private native void _cancel(long j);

    private native long _createDownloader(String str);

    private native int _download(long j);

    private native String _getDownloadFilePath(long j);

    private native Object _getMasterPlaylistInfo(long j);

    private native int _getPlaylistType(long j);

    private native Object _getSubUrls(long j);

    private native Object _getSubUrls(long j, String str);

    private native void _releaseDownloader(long j);

    private native void _writeHlsNodeInfo(long j, Object obj);

    private native void _writeTsNodeInfo(long j, Object obj);

    static {
        CacheModuleLoader.loadLibrary();
    }

    public void allDownloadCompleted() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _allDownloadCompleted(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "allDownloadCompleted", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public void cancel() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _cancel(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "can1", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public int download() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                return _download(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "dow", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
                return -1;
            }
        }
        return -1;
    }

    public String getDownloadFilePath() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                return _getDownloadFilePath(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "getDownloadFilePath", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
                return null;
            }
        }
        return null;
    }

    public MasterPlaylist getMasterPlaylist() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                return (MasterPlaylist) _getMasterPlaylistInfo(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "getMasterPlaylist", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
                return null;
            }
        }
        return null;
    }

    public void release() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _releaseDownloader(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "rel", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
        this.nativeHandler = 0L;
    }

    public PlayListType getType() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                int i_getPlaylistType = _getPlaylistType(j);
                if (i_getPlaylistType != 0) {
                    if (i_getPlaylistType != 1) {
                        if (i_getPlaylistType != 2) {
                            if (i_getPlaylistType != 3) {
                                if (i_getPlaylistType != 4) {
                                    return PlayListType.Unknown;
                                }
                                return PlayListType.Event;
                            }
                            return PlayListType.Vod;
                        }
                        return PlayListType.Live;
                    }
                    return PlayListType.MasterPlaylist;
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "gty", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
            return PlayListType.Unknown;
        }
        return PlayListType.Unknown;
    }

    public PlaylistDownloaderItem(String str) {
        if (CacheModuleLoader.inited) {
            try {
                this.nativeHandler = _createDownloader(str);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "<i", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public void writeHlsNodeInfo(CacheFileManager.HlsCacheNodeInfo hlsCacheNodeInfo) {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _writeHlsNodeInfo(j, hlsCacheNodeInfo);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "writeHlsNodeInfo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public void writeTsNodeInfo(CacheFileManager.TsCacheNodeInfo tsCacheNodeInfo) {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _writeTsNodeInfo(j, tsCacheNodeInfo);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "writeTsNodeInfo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public List<String> getSubUrls(String str) {
        Object obj_getSubUrls;
        long j = this.nativeHandler;
        if (j == 0) {
            return null;
        }
        try {
            obj_getSubUrls = _getSubUrls(j, str);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "getSubUrls", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            try {
                obj_getSubUrls = _getSubUrls(this.nativeHandler);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.PlaylistDownloaderItem", "getSubUrls", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e2.getMessage()));
                obj_getSubUrls = null;
            }
        }
        if (obj_getSubUrls == null) {
            return null;
        }
        return (LinkedList) obj_getSubUrls;
    }
}
