package com.minigame.merge.miniapphost.process;

import X.C487860Ixx;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.util.StorageUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class InteractHostProcessProviderImpl implements InteractHostProcessProvider {
    @Override // com.minigame.merge.miniapphost.process.InteractHostProcessProvider
    public String getSidJson(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        String sidJson = StorageUtil.getSidJson(application, appId);
        Intrinsics.checkNotNullExpressionValue(sidJson, "getSidJson(context, appId)");
        return sidJson;
    }

    @Override // com.minigame.merge.miniapphost.process.InteractHostProcessProvider
    public Bundle getUserInfo(String str) {
        return C487860Ixx.LIZ(((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(str));
    }

    @Override // com.minigame.merge.miniapphost.process.InteractHostProcessProvider
    public String getPlatformSession(String str) {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("InteractHostProcessProviderImpl", "getPlatformSession appId is empty");
            return null;
        }
        return StorageUtil.getSessionByAppid(application, str);
    }

    @Override // com.minigame.merge.miniapphost.process.InteractHostProcessProvider
    public Long getPlatformSessionExpiredTime(String str) {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("InteractHostProcessProviderImpl", "getPlatformSessionExpiredTime appId is empty");
            return null;
        }
        return Long.valueOf(StorageUtil.getSessionExpiredTimeByAppid(application, str));
    }

    @Override // com.minigame.merge.miniapphost.process.InteractHostProcessProvider
    public void saveSidJson(String appId, String sidJsonString) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(sidJsonString, "sidJsonString");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        StorageUtil.saveSidJson(application, appId, sidJsonString);
    }

    @Override // com.minigame.merge.miniapphost.process.InteractHostProcessProvider
    public void savePlatformSession(String appId, String platformSession, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(platformSession, "platformSession");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId");
            sb.append(appId);
            sb.append("platformSession");
            sb.append(platformSession);
            sb.append("expiredTime");
            sb.append(appId);
            BdpLogger.d("InteractHostProcessProviderImpl", StringBuilderCache.release(sb));
        }
        if (!TextUtils.isEmpty(appId) && !TextUtils.isEmpty(platformSession)) {
            StorageUtil.saveSession(application, appId, platformSession, j);
        }
    }
}
