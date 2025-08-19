package com.ss.android.ugc.aweme.miniapp.ad.download;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import org.json.JSONObject;

@RemoteInterface(implementClass = TTDownloaderIpcProvider.class)
/* loaded from: classes35.dex */
public interface ITTDownloaderIpcProvider extends IpcInterface {
    void action(String str, long j, int i, JSONObject jSONObject, JSONObject jSONObject2, @Callback IpcBaseCallback<JSONObject> ipcBaseCallback);

    void bind(int i, JSONObject jSONObject, @Callback IpcBaseCallback<JSONObject> ipcBaseCallback);

    @SyncIpc
    String getDownloadModelInfo();

    @SyncIpc
    boolean isDownloaded(String str);

    void unbind(String str, int i);
}
