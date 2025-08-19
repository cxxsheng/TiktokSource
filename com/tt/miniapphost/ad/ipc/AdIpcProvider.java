package com.tt.miniapphost.ad.ipc;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import java.util.List;
import org.json.JSONObject;

@RemoteInterface(implementClass = AdIpcProviderImpl.class)
/* loaded from: classes40.dex */
public interface AdIpcProvider extends IpcInterface {
    void adDownload(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, @Callback IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback);

    void adTrackUrls(List<String> list, JSONObject jSONObject);

    void bindAdDownload(JSONObject jSONObject, int i, @Callback IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback);

    void cancelAdDownload(JSONObject jSONObject, @Callback IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback);

    void dealMannorMethod(String str, String str2, String str3, JSONObject jSONObject, String str4, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    void iLokiReturn(String str, boolean z, int i, String str2);

    void logAdEvent(String str, String str2, long j, long j2, String str3, JSONObject jSONObject, int i);

    void logAdEventV3(String str, JSONObject jSONObject);

    void onTrackEvent(JSONObject jSONObject);

    void preload(String str, List<String> list);

    void startLive(String str, String str2, String str3, String str4, int i, Boolean bool);

    void storeAdDataFromIPC(String str, String str2, String str3, String str4);

    void unbindAdDownload(JSONObject jSONObject, int i, @Callback IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback);
}
