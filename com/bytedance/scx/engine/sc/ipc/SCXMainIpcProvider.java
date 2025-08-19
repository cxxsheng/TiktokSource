package com.bytedance.scx.engine.sc.ipc;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.scx.constants.MsgBean;
import com.bytedance.scx.engine.sc.ipc.impl.SCXMainIpcProviderImpl;
import org.json.JSONObject;

@RemoteInterface(implementClass = SCXMainIpcProviderImpl.class)
/* loaded from: classes35.dex */
public interface SCXMainIpcProvider extends IpcInterface {
    void dispatchMsg(MsgBean msgBean, JSONObject jSONObject, @Callback IpcBaseCallback<String> ipcBaseCallback);

    Object invokeSoftMethod(String str, String str2, String str3);

    void monitorException(String str, String str2);

    void monitorTimeStatistics(JSONObject jSONObject);

    void onEventV3(String str, JSONObject jSONObject);
}
