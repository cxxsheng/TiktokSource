package com.minigame.merge.miniapp.process.bdpipc.host;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.minigame.merge.miniapp.business.permission.MultiplePermissionEntity;
import java.util.List;

@RemoteInterface(implementClass = MainCustomIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface MainCustomIpcProvider extends IpcInterface {
    @SyncIpc
    Boolean anchorRequire(String str, String str2);

    void callHostLifecycleAction(String str, String str2, int i);

    @SyncIpc
    String getDomainCookie(String str);

    @SyncIpc
    List<String> getExposeVidList();

    void getLocalPhoneNumber(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void getLocalPhoneNumberToken(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @SyncIpc
    String getLoginCookie();

    @SyncIpc
    String getNetCommonParams();

    @SyncIpc
    List<String> getPermissionDialogABTestMPID();

    @SyncIpc
    MultiplePermissionEntity getPolyPermissionConfig();

    @SyncIpc
    Bundle getUserInfo(String str);

    @SyncIpc
    String getVideoPreEditSettings();

    @SyncIpc
    String getXTTToken();

    void handleMiniAppToFavoriteMiniAppList(String str, int i);

    void handleUserRelation(String str, String str2, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @SyncIpc
    Boolean isOnWhiteList();

    @SyncIpc
    boolean isSideMenuInMainPageSync();

    void logMisc(String str, String str2);

    void minigameStatusChange(Bundle bundle);

    void notifyUnityGameAlreadyLoaded(String str);

    void onMiniAppLifeCycleChange(String str, String str2);

    @SyncIpc
    boolean openScGameUseMerge();

    void operateNovelFM(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void preloadGameEnv();

    void preloadMiniApp(String str, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void registerGCCallback(@Callback IpcBaseCallback<Long> ipcBaseCallback);

    void releaseHostVideo(@Callback IpcBaseCallback<Long> ipcBaseCallback);

    void reportColdBootManually(String str);

    void tryOpenMainActivity();

    void updateDomainCookie(String str, List<String> list);

    void updateRecentlyUsedRecord(String str);

    void uploadAlog(String str);

    void uploadFeedback(String str, String str2, @Callback IpcBaseCallback<String> ipcBaseCallback);
}
