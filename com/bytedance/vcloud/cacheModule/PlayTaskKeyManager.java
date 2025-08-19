package com.bytedance.vcloud.cacheModule;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.cacheModule.utils.CmLog;

/* loaded from: classes49.dex */
public class PlayTaskKeyManager {
    public static final String TAG;

    public static class PlayTaskKeyManagerInner {
        public static final PlayTaskKeyManager sInstance = new PlayTaskKeyManager();
    }

    private native void _removePlayTask(String str);

    private native void _savePlayNodeInfo(String str);

    public static PlayTaskKeyManager getInstance() {
        return PlayTaskKeyManagerInner.sInstance;
    }

    static {
        CacheModuleLoader.loadLibrary();
        TAG = "PlayTaskKeyManager";
    }

    public void onPlayTaskOpen(String str) {
        if (CacheModuleLoader.inited) {
            try {
                _savePlayNodeInfo(str);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlayTaskKeyManager", "onPlayTaskOpen", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }

    public void removePlayTask(String str) {
        if (CacheModuleLoader.inited) {
            try {
                _removePlayTask(str);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlayTaskKeyManager", "removePlayTask", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                CmLog.w(TAG, O.C("api-native not match: ", e.getMessage()));
            }
        }
    }
}
