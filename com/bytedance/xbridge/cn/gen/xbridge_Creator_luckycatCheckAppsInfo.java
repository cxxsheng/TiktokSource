package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatCheckAppsInfo {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fw1
            public final String a = "luckycatCheckAppsInfo";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                int i;
                JSONArray jSONArrayLIZ = C1151070fx0.LIZ(xReadableMap, "pkg_list");
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                Context appContext = luckyCatConfigManager.getAppContext();
                int i2 = 0;
                if (appContext != null) {
                    JSONObject jSONObject = new JSONObject();
                    if (jSONArrayLIZ != null) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            int length = jSONArrayLIZ.length();
                            int i3 = 0;
                            while (i3 < length) {
                                JSONObject jSONObject3 = new JSONObject();
                                String string = JSONArrayProtectorUtils.getString(jSONArrayLIZ, i3);
                                if (!TextUtils.isEmpty(string)) {
                                    try {
                                        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(appContext.getPackageManager(), string, i2);
                                        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                try {
                                                    try {
                                                        jSONObject3.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode());
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc18", "h", "java/lang/Throwable", ProfileManager.VERSION);
                                                        c1151110fx4.LIZ(0, jSONObject, th.toString());
                                                        return;
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc18", "h", "java/lang/Exception", ProfileManager.VERSION);
                                                    jSONObject3.put("is_install", 0);
                                                    jSONObject2.put(string, jSONObject3);
                                                    i3++;
                                                    i2 = 0;
                                                }
                                            } else {
                                                jSONObject3.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
                                            }
                                            jSONObject3.put("version_name", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                                            boolean z = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled;
                                            if (z) {
                                                i = 1;
                                            } else {
                                                i = 0;
                                            }
                                            jSONObject3.put("is_install", i);
                                            if (!z && !TextUtils.isEmpty(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName)) {
                                                jSONObject3.put("is_install", 1);
                                                C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_app_install_error", null);
                                            }
                                        } else {
                                            jSONObject3.put("is_install", i2);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                    }
                                }
                                jSONObject2.put(string, jSONObject3);
                                i3++;
                                i2 = 0;
                            }
                            jSONObject.put("apps_info", jSONObject2);
                        } catch (Throwable th2) {
                            th = th2;
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc18", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            c1151110fx4.LIZ(0, jSONObject, th.toString());
                            return;
                        }
                    }
                    c1151110fx4.LIZ(1, jSONObject, "success");
                    return;
                }
                c1151110fx4.LIZ(0, new JSONObject(), "context_null");
            }
        };
    }
}
