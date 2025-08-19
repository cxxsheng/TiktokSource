package com.ss.android.ugc.aweme.miniapp.bdp.ipc;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import org.json.JSONObject;

@RemoteInterface(implementClass = AwemePayIPCProviderImpl.class)
/* loaded from: classes30.dex */
public interface AwemePayIPCProvider extends IpcInterface {
    void checkLynxNotExistAndGetContainerId(int i, String str, String str2, Integer num, String str3, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void destroyLynxModal(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void sendLynxEvent(String str, String str2, String str3, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void sendMsgToJsCore(String str, String str2, String str3, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void updateLynxModal(String str, JSONObject jSONObject, @Callback IpcBaseCallback<String> ipcBaseCallback);
}
