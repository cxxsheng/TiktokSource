package com.minigame.merge.miniapp.process.bdpipc.host;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Event;
import com.bytedance.bdp.bdpbase.ipc.annotation.NotDispatched;
import com.bytedance.bdp.bdpbase.ipc.annotation.OneWay;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.List;

@RemoteInterface(implementClass = MainInnerIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface MainInnerIpcProvider extends IpcInterface {
    void addHostEventListener(String str, String str2);

    void addToFavoriteSet(String str);

    void backApp(boolean z, String str, boolean z2, boolean z3, String str2, boolean z4, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    @SyncIpc
    List<String> getFavoriteSetList();

    @SyncIpc
    String getPlatformSession(String str);

    @SyncIpc
    Long getPlatformSessionExpiredTime(String str);

    void getSnapshot(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @SyncIpc
    String getSpData(String str, String str2, String str3);

    @SyncIpc
    Boolean hostOnForeground();

    void hostPreloadBoxMiniApp(String str, String str2, int i);

    void hostPreloadMiniApp(String str, String str2, int i);

    void initMiniProcessMonitor(String str);

    @SyncIpc
    Boolean isInJumpList(String str);

    void jumpToAppFromOpenSchema(String str, String str2, boolean z);

    void jumpTpApp(String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z, String str7, String str8, boolean z2);

    void logEventFlush();

    @Event
    void logEventV1(String str, String str2, String str3, long j, long j2, String str4);

    @Event
    void logEventV3(String str, String str2);

    @Event
    @NotDispatched
    @OneWay
    void logEventV3Async(String str, String str2);

    void notifyMiniAppProcessCrash(String str, String str2);

    void notifyPreloadEmptyProcess();

    void openFloatMiniProgram(String str, String str2, Boolean bool, String str3);

    void openMiniGame(String str, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    void openMiniGameView(String str, String str2, String str3, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void openUiAutoTestDebug(String str, String str2, String str3, String str4, SchemaInfo schemaInfo, String str5, String str6);

    void removeFromFavoriteSet(String str);

    void removeHostEventListener(String str, String str2);

    void removeSpData(String str, String str2);

    void requestPrefetchInfo(String str);

    void restartApp(String str, String str2);

    void savePlatformSession(String str, String str2, Long l);

    void saveSpData(String str, String str2, String str3);

    void sendToRemoteDevTool(String str, String str2, String str3);

    void startKeepLiveActivity();

    void updateFavoriteSet(List<String> list);

    void updateJumpList(String str, String str2, boolean z, boolean z2, boolean z3);
}
