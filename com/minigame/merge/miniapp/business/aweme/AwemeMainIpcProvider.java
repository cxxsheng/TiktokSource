package com.minigame.merge.miniapp.business.aweme;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = AwemeMainIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface AwemeMainIpcProvider extends IpcInterface {
    void awemeFollow(int i, String str, String str2, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void cacheShareScreenshotContent(String str, String str2, Bundle bundle, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void getMainProcessPayTimelineData(String str, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void getTeenMode(String str, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    @SyncIpc
    boolean getTeenModeSync();

    void installPlugin(String str, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    @SyncIpc
    boolean skipRealNameAuth();
}
