package com.bytedance.common.support;

import X.C0HN3;
import X.C0HZA;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.support.impl.PushCommonParamService;
import com.bytedance.common.support.impl.PushConfigurationService;
import com.bytedance.common.support.impl.SecurityService;
import com.bytedance.common.support.service.IPushCommonParamService;
import com.bytedance.common.support.service.IPushConfigurationService;
import com.bytedance.common.support.service.ISecurityService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushCommonSupport implements IPushCommonSupport {
    public static volatile IPushCommonParamService pushCommonParamService;
    public static IPushCommonSupport pushCommonSupport;
    public static volatile IPushConfigurationService pushConfigurationService;
    public static volatile ISecurityService securityService;
    public volatile C0HN3 pushSdkMonitorService;

    @Override // com.bytedance.common.support.IPushCommonSupport
    public IPushCommonConfiguration getIPushCommonConfiguration() {
        return getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration;
    }

    public static IPushCommonSupport getInstance() {
        if (pushCommonSupport == null) {
            synchronized (PushCommonSupport.class) {
                if (pushCommonSupport == null) {
                    pushCommonSupport = new PushCommonSupport();
                }
            }
        }
        return pushCommonSupport;
    }

    @Override // com.bytedance.common.support.IPushCommonSupport
    public IPushCommonParamService getPushCommonParamService() {
        if (pushCommonParamService == null) {
            synchronized (this) {
                if (pushCommonParamService == null) {
                    pushCommonParamService = new PushCommonParamService();
                }
            }
        }
        return pushCommonParamService;
    }

    @Override // com.bytedance.common.support.IPushCommonSupport
    public IPushConfigurationService getPushConfigurationService() {
        if (pushConfigurationService == null) {
            synchronized (this) {
                if (pushConfigurationService == null) {
                    pushConfigurationService = new PushConfigurationService();
                }
            }
        }
        return pushConfigurationService;
    }

    @Override // com.bytedance.common.support.IPushCommonSupport
    public ISecurityService getSecurityService() {
        if (securityService == null) {
            synchronized (this) {
                if (securityService == null) {
                    securityService = new SecurityService();
                }
            }
        }
        return securityService;
    }

    @Override // com.bytedance.common.support.IPushCommonSupport
    public C0HN3 getICommonPushSdkMonitorService() {
        if (this.pushSdkMonitorService == null) {
            synchronized (this) {
                if (this.pushSdkMonitorService == null) {
                    try {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.service.manager.PushServiceManager").getMethod(FetchV3Method.METHOD_GET, new Class[0]), null, new Object[0]);
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getMethod("getPushExternalService", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
                        this.pushSdkMonitorService = (C0HN3) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2.getClass().getMethod("getPushSdkMonitorService", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, new Object[0]);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.com.sup.PushCommonSupport", "getICommonPushSdkMonitorService", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        C0HZA.LJ("PushCommonSupport", "error when getPushSdkMonitorService,use default");
                        this.pushSdkMonitorService = new C0HN3() { // from class: X.0HB0
                            @Override // X.C0HN3
                            public final void onRequestSuccess(String str, String str2, String str3, long j) {
                                C0HZA.LJIIIZ("DefaultCommonPushSdkMonitorServiceImpl", "onRequestSuccess");
                            }

                            @Override // X.C0HN3
                            public final void onRequestFailed(String str, String str2, String str3, String str4, long j) {
                                C0HZA.LJIIIZ("DefaultCommonPushSdkMonitorServiceImpl", "onRequestFailed");
                            }

                            @Override // X.C0HN3
                            public final void onRequestSuccess(String str, String str2, String str3, long j, JSONObject jSONObject) {
                                C0HZA.LJIIIZ("DefaultCommonPushSdkMonitorServiceImpl", "onRequestSuccess v2");
                            }

                            @Override // X.C0HN3
                            public final void onRequestFailed(String str, String str2, String str3, String str4, long j, JSONObject jSONObject) {
                                C0HZA.LJIIIZ("DefaultCommonPushSdkMonitorServiceImpl", "onRequestFailed v2");
                            }
                        };
                    }
                }
            }
        }
        return this.pushSdkMonitorService;
    }
}
