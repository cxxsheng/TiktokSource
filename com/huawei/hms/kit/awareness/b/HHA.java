package com.huawei.hms.kit.awareness.b;

import X.C0HZA;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptions;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultInitLancetFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IInitLancetFlavorService;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HHA {
    public static volatile HHA b;
    public JSONObject c;

    public static HHA a() {
        if (b == null) {
            synchronized (HHA.class) {
                if (b == null) {
                    b = new HHA();
                }
            }
        }
        return b;
    }

    private boolean c() {
        return this.c != null;
    }

    public void a(Context context) throws JSONException {
        AGConnectOptions options = AGConnectInstance.getInstance().getOptions();
        String string = options.getString("service/analytics/collector_url");
        String string2 = options.getString("client/app_id");
        String string3 = options.getString("client/package_name");
        String string4 = options.getString("client/api_key");
        String string5 = options.getString("region");
        if (string == null && string2 == null && string3 == null && string4 == null && string5 == null) {
            com.huawei.hms.kit.awareness.b.a.c.d("AGConnectConfigReader", "urls/appId/packageName is null in agconnect-services.json file", new Object[0]);
            try {
                String nameForUid = context.getPackageManager().getNameForUid(Process.myUid());
                if (com.huawei.hms.kit.awareness.barrier.internal.f.c.a(nameForUid)) {
                    com.huawei.hms.kit.awareness.b.a.c.d("AGConnectConfigReader", "cannot get uid for fast app", new Object[0]);
                    return;
                }
                ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), nameForUid, 128);
                Object obj = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData.get(Constants.HUAWEI_HMS_CLIENT_APPID);
                if (obj == null) {
                    com.huawei.hms.kit.awareness.b.a.c.d("AGConnectConfigReader", "appid is null", new Object[0]);
                    return;
                }
                string2 = String.valueOf(obj);
                string = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData.getString("collector_url");
                string3 = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData.getString("packageName");
                string5 = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData.getString("region");
                string4 = "";
            } catch (PackageManager.NameNotFoundException unused) {
                com.huawei.hms.kit.awareness.b.a.c.d("AGConnectConfigReader", "cannot get pkgName for fast app", new Object[0]);
                return;
            }
        }
        if (!com.huawei.hms.kit.awareness.b.a.a.a(string5) || string3 == null || string2 == null) {
            com.huawei.hms.kit.awareness.b.a.c.d("AGConnectConfigReader", "region/appId/packageName is null or invalid, region: {0}, appId: {1}, packageName: {2}", string5, string2, string3);
            return;
        }
        String str = string != null ? string : "";
        try {
            JSONObject jSONObject = new JSONObject("{}");
            this.c = jSONObject;
            jSONObject.put("urls", str);
            this.c.put("appId", string2);
            this.c.put("packageName", string3);
            this.c.put("sdkVersion", "3.4.0.302");
            this.c.put("apiKey", string4);
            this.c.put("region", string5);
        } catch (JSONException unused2) {
            com.huawei.hms.kit.awareness.b.a.c.d("AGConnectConfigReader", "build mCfgStatusJson failed", new Object[0]);
            this.c = null;
        }
    }

    public JSONObject b() {
        return com_huawei_hms_kit_awareness_b_HHA_com_ss_android_ugc_aweme_lancet_AwarenessInitLancet_b(this);
    }

    public JSONObject com_huawei_hms_kit_awareness_b_HHA__b$___twin___() {
        if (c()) {
            return this.c;
        }
        throw new HHG(10008, "a pattern error happened in agc file!");
    }

    public static JSONObject com_huawei_hms_kit_awareness_b_HHA_com_ss_android_ugc_aweme_lancet_AwarenessInitLancet_b(HHA hha) throws JSONException {
        JSONObject jSONObject;
        IInitLancetFlavorService iInitLancetFlavorServiceLIZJ;
        C0HZA.LIZIZ("AwarenessInitHelper", "on com.huawei.hms.kit.awareness.b.HHA#b invoke");
        try {
            jSONObject = hha.com_huawei_hms_kit_awareness_b_HHA__b$___twin___();
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when call HHA#b:");
            sb.append(th.getLocalizedMessage());
            C0HZA.LJ("AwarenessInitHelper", StringBuilderCache.release(sb));
            jSONObject = null;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInitLancetFlavorService.class, false);
        if (serviceFromMap != null) {
            iInitLancetFlavorServiceLIZJ = (IInitLancetFlavorService) serviceFromMap;
        } else {
            iInitLancetFlavorServiceLIZJ = DefaultInitLancetFlavorService.LIZJ();
        }
        iInitLancetFlavorServiceLIZJ.LIZIZ();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            try {
                C0HZA.LIZIZ("AwarenessInitHelper", "backup build HHA#b result");
                jSONObject.put("urls", "datacollector-drcn.dt.hicloud.com,datacollector-drcn.dt.dbankcloud.cn");
                jSONObject.put("appId", "10652857");
                jSONObject.put("packageName", "com.ss.android.ugc.aweme");
                jSONObject.put("sdkVersion", "3.4.0.302");
                jSONObject.put("apiKey", "CV5JDMeaOTqEYIg+S+VRGrfUQGETZ2/I7CNsMX4vfNZ+9xHNKX1xUNvemSdKiiV/IzDXJGFozt0MUbWAgPrA2k6Owapf");
                jSONObject.put("region", "CN");
            } catch (JSONException e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error when build HHA#b result:");
                sb2.append(e.getLocalizedMessage());
                C0HZA.LJ("AwarenessInitHelper", StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("backup awareness config:");
            sb3.append(jSONObject);
            C0HZA.LIZIZ("AwarenessInitHelper", StringBuilderCache.release(sb3));
        }
        return jSONObject;
    }
}
