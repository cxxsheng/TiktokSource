package com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import org.json.JSONObject;

@RemoteInterface(implementClass = AwemeIpcProviderImpl.class)
/* loaded from: classes30.dex */
public interface AwemeIpcProvider extends IpcInterface {
    void followAwemeAccountWithOutJump(String str, String str2, int i, int i2, int i3, String str3, int i4, String str4, String str5, @Callback IpcBaseCallback<Integer> ipcBaseCallback);

    void getAwemeSideMenuInMainPage(@Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    @SyncIpc
    boolean getAwemeSideMenuInMainPageSync();

    void getChannelMsg(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    void getTokenCommand(String str, int i, String str2, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    @SyncIpc
    Bundle getUser(String str);

    @SyncIpc
    Bundle getUserInfo(String str);

    void handlePageEventListener(String str, boolean z, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void loadRecentContact(@Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void logEventV1(String str, String str2, String str3, long j, long j2, String str4);

    void logEventV3(String str, JSONObject jSONObject);

    void requestAuthCode(String str, String str2, String str3, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void requestAuthTicket(String str, String str2, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void requestGetAuthInfo(String str, String str2, String str3, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void sendPageEvent(String str, JSONObject jSONObject);

    void setIsCanShowShareFlow(boolean z);

    void showAwemeSideBarAnimGuide(String str, String str2, String str3, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    void showAwemeSideMenuCaption(String str, String str2, String str3, String str4, String str5, String str6, String str7, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    void tryInstallMapPlugin();

    void updateCurUser(String str);

    void updateShareDialogInfo(GlobalMicroAppParams.MicroShareInfo microShareInfo);
}
