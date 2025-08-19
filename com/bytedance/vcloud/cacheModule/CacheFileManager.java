package com.bytedance.vcloud.cacheModule;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.HashMap;

/* loaded from: classes49.dex */
public class CacheFileManager {
    public static final String TAG = "CacheFileManager";

    /* loaded from: classes42.dex */
    public enum CacheFileType {
        Unkown,
        Preload,
        Download
    }

    public static class HlsCacheNodeInfo {
        public String fileKey;
        public int version = 1;
        public int cacheStatus = NodeStatus.Cached.ordinal();
        public long expireTime = 0;
    }

    /* loaded from: classes42.dex */
    public enum NodeStatus {
        Cached,
        Caching
    }

    public static class TsCacheNodeInfo {
        public String fileKey;
        public int keyType;
        public int version = 1;
        public int cacheStatus = NodeStatus.Cached.ordinal();
    }

    public static native long _getAllHlsCacheSizeWithoutTs();

    public static native long _getAllHlsCacheSizeWithoutTs(int i);

    public static native long _getHlsCacheSizeWithoutTs(String str);

    public static native long _getHlsCacheSizeWithoutTs(String str, int i);

    public static native Object[] _getTsCacheInfos(String str);

    public static native Object[] _getTsCacheInfos(String str, int i);

    public static native boolean _isCacheKey(String str);

    public static native boolean _isCacheKey(String str, int i);

    public static native void _removeAllHlsCacheWithoutTs();

    public static native void _removeAllHlsCacheWithoutTs(int i);

    public static native void _removeHlsCacheWithoutTs(String str);

    public static native void _removeHlsCacheWithoutTs(String str, int i);

    static {
        CacheModuleLoader.loadLibrary();
    }

    public static int getKeyType(TsCacheNodeInfo tsCacheNodeInfo) {
        int i = tsCacheNodeInfo.version;
        if (i != 2 && i != 3) {
            return 0;
        }
        return tsCacheNodeInfo.keyType;
    }

    public static void clearAllPlaylistCache(CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                _removeAllHlsCacheWithoutTs(cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheFileManager", "clearAllPlaylistCache", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        _removeAllHlsCacheWithoutTs();
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.CacheFileManager", "clearAllPlaylistCache", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public static TsCacheNodeInfo[] filterSameKey(TsCacheNodeInfo[] tsCacheNodeInfoArr) {
        if (tsCacheNodeInfoArr == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (TsCacheNodeInfo tsCacheNodeInfo : tsCacheNodeInfoArr) {
            if (!map.containsKey(tsCacheNodeInfo.fileKey)) {
                map.put(tsCacheNodeInfo.fileKey, tsCacheNodeInfo);
            }
        }
        return (TsCacheNodeInfo[]) map.values().toArray(new TsCacheNodeInfo[0]);
    }

    public static long getAllPlaylistCacheSize(CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return _getAllHlsCacheSizeWithoutTs(cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheFileManager", "getAllPlaylistCacheSize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return _getAllHlsCacheSizeWithoutTs();
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.CacheFileManager", "getAllPlaylistCacheSize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                        return 0L;
                    }
                }
                return 0L;
            }
        }
        return 0L;
    }

    public static long getHlsCacheSizeWithoutTs(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return _getHlsCacheSizeWithoutTs(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheFileManager", "getHlsCacheSizeWithoutTs", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return _getHlsCacheSizeWithoutTs(str);
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.CacheFileManager", "getHlsCacheSizeWithoutTs", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                        return 0L;
                    }
                }
                return 0L;
            }
        }
        return 0L;
    }

    public static TsCacheNodeInfo[] getTsCacheInfos(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return (TsCacheNodeInfo[]) _getTsCacheInfos(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheFileManager", "getTsCacheInfos", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return (TsCacheNodeInfo[]) _getTsCacheInfos(str);
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.CacheFileManager", "getTsCacheInfos", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            }
        }
        return null;
    }

    public static boolean isCacheKey(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return _isCacheKey(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheFileManager", "isCacheKey", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return _isCacheKey(str);
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.CacheFileManager", "isCacheKey", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                        return false;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public static void removeFileCache(String str, CacheFileType cacheFileType) {
        TsCacheNodeInfo[] tsCacheNodeInfoArrFilterSameKey = filterSameKey(getTsCacheInfos(str, cacheFileType));
        removeHlsCacheWithoutTs(str, cacheFileType);
        if (tsCacheNodeInfoArrFilterSameKey == null) {
            return;
        }
        for (TsCacheNodeInfo tsCacheNodeInfo : tsCacheNodeInfoArrFilterSameKey) {
            if (getKeyType(tsCacheNodeInfo) == 1) {
                removeFileCache(tsCacheNodeInfo.fileKey, cacheFileType);
            } else {
                AVMDLDataLoader.getInstance().removeFileCache(tsCacheNodeInfo.fileKey);
            }
        }
    }

    public static void removeHlsCacheWithoutTs(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                _removeHlsCacheWithoutTs(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.CacheFileManager", "removeHlsCacheWithoutTs", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        _removeHlsCacheWithoutTs(str);
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.CacheFileManager", "removeHlsCacheWithoutTs", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v3 long) = (r1v2 long), (r1v4 long) binds: [B:17:0x003e, B:13:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long getCacheSize(java.lang.String r10, com.bytedance.vcloud.cacheModule.CacheFileManager.CacheFileType r11) {
        /*
            long r8 = getHlsCacheSizeWithoutTs(r10, r11)
            r6 = 0
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 > 0) goto Lc
            r8 = -1
        Lc:
            com.bytedance.vcloud.cacheModule.CacheFileManager$TsCacheNodeInfo[] r0 = getTsCacheInfos(r10, r11)
            com.bytedance.vcloud.cacheModule.CacheFileManager$TsCacheNodeInfo[] r5 = filterSameKey(r0)
            if (r5 != 0) goto L17
            return r8
        L17:
            int r4 = r5.length
            r3 = 0
        L19:
            if (r3 >= r4) goto L41
            r2 = r5[r3]
            int r1 = getKeyType(r2)
            r0 = 1
            if (r1 != r0) goto L32
            java.lang.String r0 = r2.fileKey
            long r1 = getCacheSize(r0, r11)
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto L2f
        L2e:
            long r8 = r8 + r1
        L2f:
            int r3 = r3 + 1
            goto L19
        L32:
            com.ss.mediakit.medialoader.AVMDLDataLoader r1 = com.ss.mediakit.medialoader.AVMDLDataLoader.getInstance()
            java.lang.String r0 = r2.fileKey
            long r1 = r1.getCacheSize(r0)
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto L2f
            goto L2e
        L41:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.vcloud.cacheModule.CacheFileManager.getCacheSize(java.lang.String, com.bytedance.vcloud.cacheModule.CacheFileManager$CacheFileType):long");
    }
}
