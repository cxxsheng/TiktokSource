package com.ss.android.mannor_core.utils;

import X.C1544500qBZ;
import X.C1558210qXg;
import X.C1565470qjO;
import X.C1565890qk4;
import X.C1565900qk5;
import X.C1565940qk9;
import X.C190B;
import X.C19568511aS;
import X.C2024807pj;
import X.C2060807vX;
import X.C21428618mn;
import X.InterfaceC1565920qk7;
import X.InterfaceC1565930qk8;
import X.InterfaceC21430118n2;
import android.content.Context;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.atm.api.AtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class MannorConfigUtils {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(C190B c190b) throws JSONException {
        IHostContextDepend iHostContextDepend;
        Context applicationContext;
        String deviceId;
        Integer numValueOf;
        String channel;
        Long lValueOf;
        String updateVersion;
        String packageName;
        Unit unit;
        InterfaceC21430118n2 interfaceC21430118n2;
        InterfaceC1565930qk8 interfaceC1565930qk8;
        C2024807pj c2024807pjLIZIZ;
        if (c190b != null) {
            if (c190b.LIZ != null) {
                C1565470qjO.LIZJ.LIZIZ(new ALambdaS915S0100000_31(c190b, 117));
            }
            C2060807vX c2060807vX = C19568511aS.LIZ.get();
            boolean z = false;
            if (c2060807vX != null && (c2024807pjLIZIZ = c2060807vX.LIZIZ()) != null && c2024807pjLIZIZ.LIZ()) {
                z = true;
            }
            if (z && (interfaceC1565930qk8 = (InterfaceC1565930qk8) BaseSdkServiceManager.getService$default(new BaseSdkServiceManager() { // from class: X.0qk6
            }, InterfaceC1565930qk8.class, null, 2, null)) != null) {
                interfaceC1565930qk8.LIZ();
            }
            C1565940qk9 c1565940qk9 = c190b.LJ;
            if (c1565940qk9 != null && (interfaceC21430118n2 = c1565940qk9.LIZ) != null) {
                AtmSDK atmSDK = AtmSDK.INSTANCE;
                C21428618mn c21428618mn = new C1565890qk4().LIZ;
                c21428618mn.LIZ = interfaceC21430118n2;
                atmSDK.init(c21428618mn);
            }
            C1558210qXg c1558210qXg = c190b.LIZLLL;
            if (c1558210qXg != null && c1558210qXg.LIZLLL == null) {
                try {
                    InterfaceC1565920qk7 interfaceC1565920qk7 = (InterfaceC1565920qk7) BaseSdkServiceManager.getService$default(new BaseSdkServiceManager() { // from class: X.0qk6
                    }, InterfaceC1565920qk7.class, null, 2, null);
                    if (interfaceC1565920qk7 == null) {
                        unit = null;
                    } else {
                        interfaceC1565920qk7.init(c190b.LIZLLL);
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.mannor_core.ut.MannorConfigUtils", "complementConfig", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            C1565900qk5 c1565900qk5 = c190b.LJIIIIZZ;
            if ((c1565900qk5 == null || c1565900qk5.LIZ == null) && (iHostContextDepend = C1544500qBZ.LIZLLL) != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null) {
                SDKMonitorUtils.setConfigUrl("443177", CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/appmonitor/v4/settings"));
                SDKMonitorUtils.setDefaultReportUrl("443177", CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/collect/"));
                JSONObject jSONObject = new JSONObject();
                IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend2 == null) {
                    deviceId = null;
                } else {
                    deviceId = iHostContextDepend2.getDeviceId();
                }
                jSONObject.put("device_id", deviceId);
                IHostContextDepend iHostContextDepend3 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend3 == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(iHostContextDepend3.getAppId());
                }
                jSONObject.put("host_aid", numValueOf);
                IHostContextDepend iHostContextDepend4 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend4 == null) {
                    channel = null;
                } else {
                    channel = iHostContextDepend4.getChannel();
                }
                jSONObject.put("channel", channel);
                IHostContextDepend iHostContextDepend5 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend5 == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(iHostContextDepend5.getVersionCode());
                }
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, lValueOf);
                IHostContextDepend iHostContextDepend6 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend6 == null) {
                    updateVersion = null;
                } else {
                    updateVersion = iHostContextDepend6.getUpdateVersion();
                }
                jSONObject.put("update_version_code", updateVersion);
                IHostContextDepend iHostContextDepend7 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend7 == null) {
                    packageName = null;
                } else {
                    packageName = iHostContextDepend7.getPackageName();
                }
                jSONObject.put(Constants.PACKAGE_NAME, packageName);
                SDKMonitorUtils.initMonitor(applicationContext, "443177", jSONObject, null);
                C1565900qk5 c1565900qk52 = c190b.LJIIIIZZ;
                if (c1565900qk52 == null) {
                    c1565900qk52 = new C1565900qk5();
                }
                c1565900qk52.LIZ = SDKMonitorUtils.getInstance("443177");
                c190b.LJIIIIZZ = c1565900qk52;
            }
        }
    }
}
