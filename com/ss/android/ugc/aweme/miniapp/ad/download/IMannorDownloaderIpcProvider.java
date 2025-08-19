package com.ss.android.ugc.aweme.miniapp.ad.download;

import X.InterfaceC1565110qio;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import org.json.JSONObject;

@RemoteInterface(implementClass = MannorDownloaderIpcProvider.class)
/* loaded from: classes50.dex */
public interface IMannorDownloaderIpcProvider extends IpcInterface {
    void cancelDownload(String str, String str2, JSONObject jSONObject);

    void download(String str, String str2, JSONObject jSONObject);

    void downloadOrder(String str, String str2, JSONObject jSONObject, InterfaceC1565110qio interfaceC1565110qio);

    void getAdDownloadList(String str, String str2, JSONObject jSONObject, InterfaceC1565110qio interfaceC1565110qio);

    void getDownloadManagementList(String str, String str2, JSONObject jSONObject, InterfaceC1565110qio interfaceC1565110qio);

    void getDownloadPauseTask(String str, String str2);

    void getDownloadingTask(String str, String str2);

    void getInstallStatus(String str, String str2, JSONObject jSONObject);

    void onDestroy(String str, String str2);

    void onPause(String str, String str2);

    void onResume(String str, String str2);

    void postMannorEvent(String str, String str2, JSONObject jSONObject);

    void subscribe(String str, String str2, JSONObject jSONObject);

    void unSubscribe(String str, String str2, JSONObject jSONObject);
}
