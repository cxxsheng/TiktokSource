package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils;

import X.C0I8S;
import X.C442860HIb;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.ICommonParams;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public final class j implements ICommonParams {
    public final Context LIZ;
    public String LIZIZ;

    @Override // com.bytedance.crash.ICommonParams
    public final List<String> getPatchInfo() {
        return null;
    }

    @Override // com.bytedance.crash.ICommonParams
    public final String getSessionId() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.crash.ICommonParams
    public final long getUserId() {
        try {
            return Long.parseLong(AppLog.getUserId());
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.ut.np", "gusid", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }

    @Override // com.bytedance.crash.ICommonParams
    public final Map<String, Object> getCommonParams() {
        HashMap map = new HashMap();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        map.put("aid", Integer.valueOf(appContextManager.getAppId()));
        map.put("channel", appContextManager.getChannel());
        map.put(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionName());
        map.put("version_code", Long.valueOf(appContextManager.getVersionCode()));
        map.put("update_version_code", Long.valueOf(appContextManager.getUpdateVersionCode()));
        return map;
    }

    @Override // com.bytedance.crash.ICommonParams
    public final String getDeviceId() {
        if (C442860HIb.LJ(this.LIZ)) {
            try {
                return UserService_extension.getServerDeviceId(new OfgAppIdToken(ClientKey.MicroApp, ""));
            } catch (OfgException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.ut.np", "gdevid", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getDeviceId:UserService#getServerDeviceId occurred ofg exception! err=");
                sb.append(e);
                BdpLogger.i("NpthCommonParams", StringBuilderCache.release(sb));
                return "";
            }
        }
        return KevaSpAopHook.getSharedPreferences(this.LIZ, C0I8S.LIZ, 0).getString("device_id", "");
    }

    @Override // com.bytedance.crash.ICommonParams
    public final Map<String, Integer> getPluginInfo() {
        List<String> installedPackageNames;
        try {
            HashMap map = new HashMap();
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null && (installedPackageNames = iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledPackageNames()) != null && !installedPackageNames.isEmpty()) {
                for (String str : installedPackageNames) {
                    map.put(str, Integer.valueOf(iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledVersionInCurrentProcess(str)));
                }
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.ut.np", "gplui", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public j(Context context) {
        new HashMap();
        this.LIZ = context;
        AppLog.addSessionHook(new i(this));
    }
}
