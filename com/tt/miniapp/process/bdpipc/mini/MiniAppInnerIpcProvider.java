package com.tt.miniapp.process.bdpipc.mini;

import android.os.Bundle;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.SafeBundle;
import com.tt.miniapp.component.nativeview.AudioStatus;
import java.util.Map;

@RemoteInterface(implementClass = MiniAppInnerIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface MiniAppInnerIpcProvider extends IpcInterface {
    @SyncIpc
    BDPAudioFocusRequest.Result acquireAudioFocusAndListen(String str, String str2, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void deleteSharedPreferences();

    void dispatchHostEventToMiniApp(String str, String str2, String str3);

    void dispatchHostEventToMiniApp(String str, String str2, String str3, String str4);

    @SyncIpc
    String getAppXContextCurrentUrl(String str);

    @SyncIpc
    Bundle getDebugInfo(String str);

    void getSnapShot(String str, String str2, int i, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void notifyLangChangeEvent(String str);

    void notifyLiveCastCommand(String str, String str2, Bundle bundle);

    void notifyUpdateSnapshot();

    void preloadContext(String str, String str2, Bundle bundle);

    void preloadLiveInteractRuntime(SchemaInfo schemaInfo);

    @SyncIpc
    boolean preloadPackage(SchemaInfo schemaInfo, int i, String str, Bundle bundle);

    @SyncIpc
    String prepareLaunch(SchemaInfo schemaInfo, SafeBundle safeBundle);

    void reportMiniAppBatchLog(String str, String str2, String str3, Map<String, Object> map, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void sendAudioStatus(String str, AudioStatus audioStatus);

    void sendToV8DebuggerMessage(String str, String str2);

    void sendToWebviewDebuggerMessage(String str, String str2);

    void showSchemaCheckFailDialog(String str, String str2, boolean z);

    void syncTTRequestPrefetchInfo(String str, String str2);

    void transferPrefetchInfo(Bundle bundle);

    void updateAnchorBtnState(String str);
}
