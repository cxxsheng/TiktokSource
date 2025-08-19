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
public class PlaylistLoaderItem {
    public static final String TAG = "PlaylistDownloaderItem";
    public long nativeHandler;

    public enum PlayListType {
        Unknown,
        MasterPlaylist,
        Live,
        Vod,
        Event
    }

    private native void _cancel(long j);

    private native long _createLoader(String str);

    private native Object _getBestStreamIndex(long j);

    private native long _getExpireTime(long j);

    private native Object _getMasterPlaylistInfo(long j);

    private native int _getPlaylistType(long j);

    private native Object _getSubUrls(long j);

    private native Object _getSubUrls(long j, String str);

    private native int _preload(long j);

    private native void _releaseLoader(long j);

    private native void _writeHlsNodeInfo(long j, Object obj);

    private native void _writeTsNodeInfo(long j, Object obj);

    static {
        CacheModuleLoader.loadLibrary();
    }

    public List<String> getSubUrls() {
        return getSubUrls(null);
    }

    public void cancel() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _cancel(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "can1", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public MasterPlaylist.BestStream getBestStreamIndex() {
        Object obj_getBestStreamIndex;
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                obj_getBestStreamIndex = _getBestStreamIndex(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "getBestStreamIndex", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        } else {
            obj_getBestStreamIndex = null;
        }
        return (MasterPlaylist.BestStream) obj_getBestStreamIndex;
    }

    public long getExpireTime() {
        long j = this.nativeHandler;
        long j_getExpireTime = 0;
        if (j != 0) {
            try {
                j_getExpireTime = _getExpireTime(j);
                return j_getExpireTime;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "getExpireTime", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
        return j_getExpireTime;
    }

    public MasterPlaylist getMasterPlaylist() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                return (MasterPlaylist) _getMasterPlaylistInfo(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "getMasterPlaylist", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
                return null;
            }
        }
        return null;
    }

    public int preload() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                return _preload(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "pre", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
                return -1;
            }
        }
        return -1;
    }

    public void release() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _releaseLoader(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "rel", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "gty", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
            return PlayListType.Unknown;
        }
        return PlayListType.Unknown;
    }

    public PlaylistLoaderItem(String str) {
        if (CacheModuleLoader.inited) {
            try {
                this.nativeHandler = _createLoader(str);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "<i", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "writeHlsNodeInfo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "writeTsNodeInfo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "getSubUrls", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            try {
                obj_getSubUrls = _getSubUrls(this.nativeHandler);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.PlaylistLoaderItem", "getSubUrls", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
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
