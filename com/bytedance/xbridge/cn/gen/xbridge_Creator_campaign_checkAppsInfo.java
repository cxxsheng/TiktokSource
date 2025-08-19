package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_campaign_checkAppsInfo {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fuh
            public final String a = "CheckAppsInfoMethod";
            public final String b = "campaign.checkAppsInfo";
            public final XBridgeMethod.Access c = XBridgeMethod.Access.PROTECT;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final XBridgeMethod.Access getAccess() {
                return this.c;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C20710515uG.LIZ(this.b);
                Integer numValueOf = null;
                XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(params, "pkg_list", null);
                Context context = (Context) provideContext(Context.class);
                if (context == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, -1, "context_null", null, 8, null);
                    return;
                }
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get appinfo size ");
                if (xReadableArrayOptArray != null) {
                    numValueOf = Integer.valueOf(xReadableArrayOptArray.size());
                }
                sb.append(numValueOf);
                campaignLogger.i(str, StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                if (xReadableArrayOptArray != null) {
                    try {
                        int size = xReadableArrayOptArray.size();
                        int i2 = 0;
                        int i3 = 0;
                        while (i3 < size) {
                            JSONObject jSONObject2 = new JSONObject();
                            String string = xReadableArrayOptArray.getString(i3);
                            if (!TextUtils.isEmpty(string)) {
                                try {
                                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), string, i2);
                                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                                        if (Build.VERSION.SDK_INT < 28) {
                                            try {
                                                jSONObject2.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
                                            } catch (Exception e) {
                                                e = e;
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.cam19", "h", "java/lang/Exception", ProfileManager.VERSION);
                                                jSONObject2.put("is_install", 0);
                                                jSONObject.put(string, jSONObject2);
                                                i3++;
                                                i2 = 0;
                                            }
                                        } else {
                                            jSONObject2.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode());
                                        }
                                        jSONObject2.put("version_name", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                                        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled) {
                                            i = 1;
                                        } else {
                                            i = 0;
                                        }
                                        jSONObject2.put("is_install", i);
                                    } else {
                                        jSONObject2.put("is_install", i2);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            }
                            jSONObject.put(string, jSONObject2);
                            i3++;
                            i2 = 0;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.bri.cam19", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        XCoreBridgeMethod.onFailure$default(this, callback, -2, th.toString(), null, 8, null);
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        String str2 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("gen app info error ");
                        sb2.append(th);
                        campaignLogger2.e(str2, StringBuilderCache.release(sb2));
                        return;
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("apps_info", jSONObject);
                onSuccess(callback, linkedHashMap, "success");
            }
        };
    }
}
