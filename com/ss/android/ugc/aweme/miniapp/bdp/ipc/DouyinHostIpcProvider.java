package com.ss.android.ugc.aweme.miniapp.bdp.ipc;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import org.json.JSONObject;

@RemoteInterface(implementClass = DouyinHostIpcProviderImpl.class)
/* loaded from: classes30.dex */
public interface DouyinHostIpcProvider extends IpcInterface {
    void invokeLiveOpenApi(String str, boolean z, JSONObject jSONObject, @Callback IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback);

    void openExplainCardSettingDialog(String str, JSONObject jSONObject, @Callback IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback);
}
