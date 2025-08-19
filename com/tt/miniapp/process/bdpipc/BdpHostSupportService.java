package com.tt.miniapp.process.bdpipc;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.business.permission.MultiplePermissionEntity;
import com.tt.miniapp.callback.CommonCallback;
import com.tt.miniapp.callback.OpenCallback;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpHostSupportService extends IBdpService {

    public interface PluginCallback {
        void onResult(String str, boolean z);
    }

    Boolean anchorRequire(String str, String str2, String str3, IpcBaseCallback<Bundle> ipcBaseCallback);

    void callHostLifecycleAction(String str, String str2, String str3, int i);

    Pair<String, Boolean> checkHostPluginInstalled(String str);

    void closeAnchorBaseActivity();

    boolean enableAnchorHandleRequire();

    boolean enableGetUserInfo();

    boolean enableHandleUserRelation();

    boolean enableUploadFeedback();

    void executeLocalTest(Context context, String str, JSONObject jSONObject, CommonCallback<Object> commonCallback);

    String getNetCommonParams();

    List<String> getPermissionDialogABTestMPID();

    MultiplePermissionEntity getPolyPermissionConfig();

    void handleMiniAppToFavoriteMiniAppList(String str, int i);

    void handleUserRelation(String str, String str2, IpcBaseCallback<String> ipcBaseCallback);

    Boolean isOnWhiteList();

    void loadMiniAppStartPlugin(PluginCallback pluginCallback);

    void logLiveCastDialogAction(String str, String str2, boolean z, String str3);

    void logLiveCastMenuItemClick(String str, String str2, boolean z);

    void logLiveCastMenuItemShow(String str, String str2, boolean z);

    void logMisc(String str, String str2);

    void notifyLifecycle(String str, String str2, String str3, int i, Bundle bundle);

    void onMiniAppLifeCycleChange(String str, String str2);

    OpenCallback openCashier(Activity activity, String str, String str2, CommonCallback<Object> commonCallback);

    OpenCallback openCertificatePage(Context context, CommonCallback<Object> commonCallback);

    void sendAuthorLiveCastingPageChanged(String str, String str2);

    Dialog showGameDialog(Context context, String str, JSONObject jSONObject);

    boolean supportAwemeCamera();

    boolean supportOpenPlatformIMContainer();

    void tryInstallHostPlugin(String str, PluginCallback pluginCallback);

    void updateRecentlyUsedRecord(String str);

    void uploadAlog(String str);

    void uploadFeedback(String str, String str2, IpcBaseCallback<String> ipcBaseCallback);
}
