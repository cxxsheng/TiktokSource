package com.tt.miniapp.process.bdpipc.host;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.NotDispatched;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import java.util.List;

@RemoteInterface(implementClass = MainCustomIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface MainCustomIpcProvider extends IpcInterface {
    @NotDispatched
    void anchorRequire(String str, String str2, String str3, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void callHostLifecycleAction(String str, String str2, String str3, int i);

    void closeAnchorBaseActivity();

    @SyncIpc
    String getDomainCookie(String str);

    @SyncIpc
    List<String> getExposeVidList();

    @SyncIpc
    String getHostTopActivityName();

    void getLocalPhoneNumber(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void getLocalPhoneNumberToken(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @SyncIpc
    String getLoginCookie();

    @SyncIpc
    String getNetCommonParams();

    @SyncIpc
    List<String> getPermissionDialogABTestMPID();

    @SyncIpc
    Bundle getUserInfo(String str);

    void handleAppContextDestroy(String str, String str2);

    void handleMiniAppToFavoriteMiniAppList(String str, int i);

    void handleUserRelation(String str, String str2, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @SyncIpc
    Boolean isOnWhiteList();

    void logMisc(String str, String str2);

    void notifyLifecycle(String str, String str2, String str3, int i, Bundle bundle);

    void onMiniAppLifeCycleChange(String str, String str2);

    void preloadGameEnv();

    void preloadMiniApp(String str, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void updateDomainCookie(String str, List<String> list);

    void updateRecentlyUsedRecord(String str);

    void uploadAlog(String str);

    void uploadFeedback(String str, String str2, @Callback IpcBaseCallback<String> ipcBaseCallback);
}
