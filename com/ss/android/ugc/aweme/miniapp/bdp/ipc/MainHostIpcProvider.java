package com.ss.android.ugc.aweme.miniapp.bdp.ipc;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import java.util.Map;
import org.json.JSONObject;

@RemoteInterface(implementClass = MainHostIpcProviderImpl.class)
/* loaded from: classes30.dex */
public interface MainHostIpcProvider extends IpcInterface {
    void addMicroAppAnchor(JSONObject jSONObject, @Callback IpcBaseCallback<Integer> ipcBaseCallback);

    void addMicroAppAnchorV2(String str, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    void addMicroAppMissionAnchor(JSONObject jSONObject, @Callback IpcBaseCallback<Integer> ipcBaseCallback);

    void cancelCutsame();

    void changeRelateState(boolean z);

    void closeFloatWindow();

    void downloadPlugin(String str);

    void gameVideoHandle(String str, String str2, String str3, int i, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @SyncIpc
    String getShareToken();

    void handleAppbrandDisablePage(String str);

    void joinGroup(JSONObject jSONObject, @Callback IpcBaseCallback<JSONObject> ipcBaseCallback);

    void liveMiniAppChooseDialog(Map<String, String> map);

    void onCloseMicroApp();

    Bundle onLiveAnchorShareMiniApp(Bundle bundle);

    void onMiniAppResume(String str);

    void onMiniAppStop(String str);

    void onV1AdEvent(String str, String str2, String str3, long j, long j2, JSONObject jSONObject);

    void pauseFeedPlayer();

    void pauseFeedPlayerAndCancelPlayTiming();

    void reportLiveAnchorShareEvent(String str, String str2, Map<String, String> map);

    void resumeFeedPlayer();

    void sendImGameInvite(JSONObject jSONObject, String str, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    void sendImMessage(int i, String str, String str2, int i2, String str3, Map<String, String> map, @Callback IpcBaseCallback<String> ipcBaseCallback);
}
