package com.minigame.merge.miniapp.container;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes4.dex */
public class HostSnapShotManager$2$1 implements IpcBaseCallback<String> {
    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
    public void onResponse(int i, String str, String str2) {
        if (i != 100) {
            if (i != 104) {
                return;
            }
            AppBrandLogger.i("HostSnapShotManager", "updateSnapShotView HostProcessNotExist clearSwipeBackground");
            throw null;
        }
        throw null;
    }
}
