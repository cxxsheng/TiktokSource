package com.minigame.merge.miniapp.process.bdpipc;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.minigame.merge.miniapp.business.permission.MultiplePermissionEntity;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpHostSupportService extends IBdpService {
    Boolean anchorRequire(String str, String str2);

    void callHostLifecycleAction(String str, String str2, int i);

    boolean enableAnchorHandleRequire();

    boolean enableGetUserInfo();

    boolean enableHandleUserRelation();

    boolean enableUploadFeedback();

    String getNetCommonParams();

    List<String> getPermissionDialogABTestMPID();

    MultiplePermissionEntity getPolyPermissionConfig();

    String getVideoPreEditSettings();

    void handleMiniAppToFavoriteMiniAppList(String str, int i);

    void handleUserRelation(String str, String str2, IpcBaseCallback<String> ipcBaseCallback);

    Boolean isOnWhiteList();

    void logMisc(String str, String str2);

    void minigameStatusChange(String str, int i, JSONObject jSONObject);

    void onMiniAppLifeCycleChange(String str, String str2);

    void operateNovelFM(String str, IpcBaseCallback<String> ipcBaseCallback);

    void updateRecentlyUsedRecord(String str);

    void uploadAlog(String str);

    void uploadFeedback(String str, String str2, IpcBaseCallback<String> ipcBaseCallback);
}
