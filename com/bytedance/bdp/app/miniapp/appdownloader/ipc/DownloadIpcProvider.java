package com.bytedance.bdp.app.miniapp.appdownloader.ipc;

import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = DownloadIpcProviderImpl.class)
/* loaded from: classes35.dex */
public interface DownloadIpcProvider extends IpcInterface {
    void cancel(BdpDownloadTask bdpDownloadTask);

    void download(BdpDownloadTask bdpDownloadTask);

    @SyncIpc
    BdpDownloadResponse getDownloadResponse(BdpDownloadTask bdpDownloadTask);

    @SyncIpc
    String getDownloadStatus(String str);

    void onAppDestroy(String str);

    void onAppPause(String str);

    void onAppResume(String str);

    void onProcessDestroy(String str);

    void pause(BdpDownloadTask bdpDownloadTask);

    void resume(BdpDownloadTask bdpDownloadTask);

    void subscribe(BdpDownloadTask bdpDownloadTask, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void unsubscribe(BdpDownloadTask bdpDownloadTask);
}
