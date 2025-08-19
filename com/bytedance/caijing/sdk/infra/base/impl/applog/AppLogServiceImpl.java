package com.bytedance.caijing.sdk.infra.base.impl.applog;

import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class AppLogServiceImpl implements AppLogService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService
    public final boolean checkInstall() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.applog.ApplogServiceImpl");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.app1.AppLogServiceImpl", "checkInstall", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService
    public final String addCommonParams(String str, boolean z) {
        return NetUtil.addCommonParams(str, z);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService
    public final void onEventV3(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.caijing.sdk.infra.base.impl.applog.AppLogServiceImpl", "com.bytedance.caijing.sdk.infra.base.impl.applog.AppLogServiceImpl", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
