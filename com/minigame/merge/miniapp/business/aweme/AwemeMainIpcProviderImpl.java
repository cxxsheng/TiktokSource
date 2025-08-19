package com.minigame.merge.miniapp.business.aweme;

import X.C0JMU;
import X.C472780IZd;
import Y.ARunnableS42S1100000_11;
import android.os.Bundle;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.aweme.BdpOpenSchemaTimelineManageService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.InstallPluginCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AwemeMainIpcProviderImpl implements AwemeMainIpcProvider {
    @Override // com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider
    public boolean getTeenModeSync() {
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService == null) {
            return false;
        }
        return bdpAwemeService.isAwemeTeenMode();
    }

    @Override // com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider
    public boolean skipRealNameAuth() {
        return ((com.byted.mgl.merge.service.api.aweme.BdpAwemeService) BdpManager.getInst().getService(com.byted.mgl.merge.service.api.aweme.BdpAwemeService.class)).skipRealNameAuth().booleanValue();
    }

    @Override // com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider
    public void getTeenMode(String str, IpcBaseCallback<Boolean> ipcBaseCallback) {
        if (!HostAppInfoUtil.getInstance().isDyBasedApp()) {
            ipcBaseCallback.onResponse(100, null, Boolean.FALSE);
        } else {
            BdpPool.execute(BdpTask.TaskType.LOGIC, new ARunnableS42S1100000_11(ipcBaseCallback, str, 1));
        }
    }

    @Override // com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider
    public void installPlugin(String str, final IpcBaseCallback<Bundle> ipcBaseCallback) {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).installPlugin(str, new InstallPluginCallback() { // from class: X.0JMX
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.InstallPluginCallback
            public final void onFail(JSONObject jSONObject) {
                ipcBaseCallback.onResponse(-1, "failed", new Bundle());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.InstallPluginCallback
            public final void onSuccess(JSONObject jSONObject) {
                ipcBaseCallback.onResponse(0, "success", new Bundle());
            }
        });
    }

    public static /* synthetic */ void lambda$getTeenMode$0(IpcBaseCallback ipcBaseCallback, String str) {
        JSONArray jSONArrayOptJSONArray;
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService == null) {
            ipcBaseCallback.onResponse(100, null, Boolean.FALSE);
            return;
        }
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_AUTH_CONFIG.toString());
        if (jSONObjectLIZLLL != null && !TextUtils.isEmpty(str) && (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("teen_mode_white_list")) != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if (str.equals(jSONArrayOptJSONArray.optString(i))) {
                    ipcBaseCallback.onResponse(100, null, Boolean.FALSE);
                    return;
                }
            }
        }
        ipcBaseCallback.onResponse(100, null, Boolean.valueOf(bdpAwemeService.isAwemeTeenMode()));
    }

    @Override // com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider
    public void getMainProcessPayTimelineData(String str, IpcBaseCallback<Bundle> ipcBaseCallback) {
        JSONObject timelineData = ((BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class)).getTimelineData(str);
        Bundle bundle = new Bundle();
        if (timelineData != null) {
            Iterator<String> itKeys = timelineData.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                long jOptLong = timelineData.optLong(next);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getMainProcessPayTimelineData key-");
                sb.append(next);
                sb.append(", value-");
                sb.append(jOptLong);
                BdpLogger.i("AwemeMainIpcProviderImpl", StringBuilderCache.release(sb));
                bundle.putLong(next, jOptLong);
            }
        }
        ipcBaseCallback.onResponse(100, null, bundle);
    }

    @Override // com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider
    public void awemeFollow(int i, String str, String str2, IpcBaseCallback<Bundle> ipcBaseCallback) {
        BdpPool.execute(BdpTask.TaskType.LOGIC, new C0JMU(i, str, str2, ipcBaseCallback));
    }

    @Override // com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider
    public void cacheShareScreenshotContent(String str, String str2, Bundle bundle, IpcBaseCallback<Bundle> ipcBaseCallback) {
        com.byted.mgl.merge.service.api.aweme.BdpAwemeService bdpAwemeService = (com.byted.mgl.merge.service.api.aweme.BdpAwemeService) BdpManager.getInst().getService(com.byted.mgl.merge.service.api.aweme.BdpAwemeService.class);
        if (bdpAwemeService == null) {
            ipcBaseCallback.onResponse(102, "aweme service is null", Bundle.EMPTY);
        } else {
            bdpAwemeService.cacheShareScreenshotContent(str, str2, bundle);
            ipcBaseCallback.onResponse(100, null, Bundle.EMPTY);
        }
    }
}
