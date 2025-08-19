package com.ss.android.ugc.aweme.kite;

import X.C0HQW;
import X.C0HQX;
import X.C0I4Y;
import X.C0I50;
import X.InterfaceC438900H2v;
import android.telephony.TelephonyManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.InitDeviceKiteAB;
import com.ss.android.ugc.aweme.utils.KiteSDKNetworkClient;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class KiteSDKServiceImpl implements IKiteSDKService {
    public static volatile KiteSDKServiceImpl LIZIZ;
    public final String LIZ = "[kite]";

    public static KiteSDKServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (KiteSDKServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new KiteSDKServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kite.IKiteSDKService
    public final void start() {
        Lazy lazy = InitDeviceKiteAB.LIZ;
        if (!((Boolean) InitDeviceKiteAB.LIZ.getValue()).booleanValue()) {
            ALog.d(this.LIZ, "实验配置关闭，直接返回");
            return;
        }
        if (!ComplianceServiceProvider.businessService().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            try {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                C0HQX c0hqx = new C0HQX(appContextManager.getApplicationContext(), appContextManager.getAppId(), appContextManager.getStringAppName());
                c0hqx.LJ = new C0I4Y() { // from class: X.0Hji
                    @Override // X.C0I4Y
                    public final void LIZ() {
                    }

                    @Override // X.C0I4Y
                    public final void LIZIZ() {
                    }

                    @Override // X.C0I4Y
                    public final String getChannel() {
                        return AppContextManager.INSTANCE.getChannel();
                    }

                    @Override // X.C0I4Y
                    public final String getVersionCode() {
                        return AppContextManager.INSTANCE.getBussinessVersionName();
                    }

                    @Override // X.C0I4Y
                    public final String getDeviceId() {
                        String serverDeviceId = AppLog.getServerDeviceId();
                        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                        return serverDeviceId;
                    }

                    @Override // X.C0I4Y
                    public final String getInstallId() {
                        String installId = AppLog.getInstallId();
                        Intrinsics.checkNotNullExpressionValue(installId, "getInstallId(...)");
                        return installId;
                    }

                    @Override // X.C0I4Y
                    public final void LIZJ(String str, JSONObject jSONObject) {
                        if (str == null) {
                            return;
                        }
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.kite.KiteSDKServiceImpl", "com.ss.android.ugc.aweme.kite.KiteSDKServiceImpl$initKiteDevice$sdkConfig$1", "onEventDepend", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                    }
                };
                c0hqx.LIZLLL = new KiteSDKNetworkClient();
                c0hqx.LJI = "C10000001072";
                c0hqx.LJFF = new InterfaceC438900H2v() { // from class: X.0Hjq
                    public final TokenCert LIZ = TokenCert.Companion.with("bpea-flow_mobile_deviceinfo");

                    @Override // X.InterfaceC438900H2v
                    public final String LIZJ(TelephonyManager telephonyManager) {
                        String simOperator = TelephonyManagerEntry.Companion.getSimOperator(telephonyManager, this.LIZ);
                        if (simOperator == null) {
                            return "";
                        }
                        return simOperator;
                    }
                };
                C0HQW c0hqwLIZ = c0hqx.LIZ();
                ALog.i(this.LIZ, "======start init kite sdk======");
                C0I50.LIZIZ(c0hqwLIZ);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kite.KiteSDKServiceImpl", "initKiteDevice", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e(this.LIZ, "======kite sdk init error======", e);
                return;
            }
        }
        ALog.w(this.LIZ, "初始化模式或者未同意隐私弹窗，直接返回");
    }
}
