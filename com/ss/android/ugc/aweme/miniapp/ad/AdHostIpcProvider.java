package com.ss.android.ugc.aweme.miniapp.ad;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import java.util.Map;
import org.json.JSONObject;

@RemoteInterface(implementClass = AdHostIpcProviderImpl.class)
/* loaded from: classes30.dex */
public interface AdHostIpcProvider extends IpcInterface {
    void addLiveMessageMethod(long j, String str, int i);

    void handleLiveJsBridge(String str, JSONObject jSONObject, @Callback IpcBaseCallback<JSONObject> ipcBaseCallback);

    void initPangleSdk(@Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void notifyLiveEvent(String str, JSONObject jSONObject);

    void onAdEvent(String str, String str2, long j, long j2, JSONObject jSONObject, String str3);

    void onC2SEvent(String str);

    void onEventV3(String str, JSONObject jSONObject);

    void removeLiveMessageMethod(long j, String str, int i);

    @SyncIpc
    boolean subscribeLiveMessage(long j, String str, Map<String, String> map, int i, @Callback IpcBaseCallback<JSONObject> ipcBaseCallback);

    void unsubscribeLiveMessage(long j);
}
