package com.ss.android.ugc.aweme.minigame.merge.bdp.ipc;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import java.util.Map;
import org.json.JSONObject;

@RemoteInterface(implementClass = MainHostIpcProviderImpl.class)
/* loaded from: classes30.dex */
public interface MainHostIpcProvider extends IpcInterface {
    void cancelCutsame();

    void downloadPlugin(String str);

    void handleAppbrandDisablePage(String str);

    void liveMiniAppChooseDialog(Map<String, String> map);

    void liveWindowAction(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void noticeVenusUpdateInfo(int i, int i2);

    void onCloseMicroApp();

    void onV1AdEvent(String str, String str2, String str3, long j, long j2, JSONObject jSONObject);
}
