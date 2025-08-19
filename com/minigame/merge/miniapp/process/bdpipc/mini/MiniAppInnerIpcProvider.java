package com.minigame.merge.miniapp.process.bdpipc.mini;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.SafeBundle;

@RemoteInterface(implementClass = MiniAppInnerIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface MiniAppInnerIpcProvider extends IpcInterface {
    @SyncIpc
    boolean checkIsProcessAlive();

    void dispatchHostEventToMiniApp(String str, String str2, String str3);

    void exitMiniGame(String str);

    @SyncIpc
    Bundle getDebugInfo(String str);

    void getSnapShot(String str, String str2, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @SyncIpc
    boolean notifyDirectPlayCommand(String str, String str2, Bundle bundle);

    void notifyLangChangeEvent(String str);

    void notifyLiveCastCommand(String str, String str2, Bundle bundle);

    void notifyUpdateSnapshot();

    void preloadContext(String str, String str2, Bundle bundle);

    void preloadPackage(SchemaInfo schemaInfo, SafeBundle safeBundle);

    @SyncIpc
    String prepareLaunch(SchemaInfo schemaInfo, SafeBundle safeBundle);

    @SyncIpc
    String prepareLaunchPlugin(SchemaInfo schemaInfo, SafeBundle safeBundle, String str);

    void sendToV8DebuggerMessage(String str, String str2);

    void subscribeFeedGame(String str, Bundle bundle, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void syncTTRequestPrefetchInfo(String str, String str2);

    void transferPrefetchInfo(Bundle bundle);
}
